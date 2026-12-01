#!/usr/bin/env python3
"""Icône, écran de démarrage et visuels de Conte en désordre, dessinés en SVG puis rendus par Chromium.

    python3 outils/icone.py     # régénère les icônes Android et iOS (déterministe)

L'icône est le visage de Djéli, le lièvre griot (le même dessin que dans le jeu, voir
ui/components/Mascot.kt) : pas de texte, lisible à 48 px. La variante de saison (fin d'année) lui met
un bonnet de fête et un collier de perles.
"""
import json
import pathlib
import subprocess
import sys
import tempfile

from PIL import Image

ROOT = pathlib.Path(__file__).resolve().parent.parent
RES = ROOT / "androidApp/src/main/res"
IOS = ROOT / "iosApp/iosApp/Assets.xcassets"
VITRINE = ROOT / "vitrine"

INK = "#3B2314"
FUR = "#C9925C"
INNER = "#F2A9A0"
MUZZLE = "#F6E3C8"
CAP = "#E2563A"
GOLD = "#F2B630"
ACTION = "#4B44B5"
ACTION_LIGHT = "#7F78E4"


def djeli(saison: bool = False) -> str:
    """Le visage de Djéli dans un repère de 100 x 100 (mêmes cotes que Mascot.kt, humeur joyeuse, sans le boubou)."""
    ears = "".join(
        f'<g transform="rotate({side * 12} {50 + side * 9} 30)">'
        f'<ellipse cx="{50 + side * 9}" cy="12" rx="7.5" ry="20" fill="{FUR}" stroke="{INK}" stroke-width="1.8"/>'
        f'<ellipse cx="{50 + side * 9}" cy="13" rx="3.8" ry="15" fill="{INNER}"/></g>'
        for side in (-1, 1)
    )
    cap = (
        f'<path d="M36 31Q50 18 64 31Z" fill="{CAP}"/>'
        f'<path d="M38 29H62" stroke="{GOLD}" stroke-width="1.6" stroke-linecap="round"/>'
    )
    if saison:
        # Fin d'année : bonnet de fête à pompon et guirlande de perles sous le menton.
        cap = (
            '<path d="M34 32Q50 14 66 32Z" fill="#CF3F2A"/>'
            '<path d="M34 31.5H66" stroke="#FFF6E5" stroke-width="3.2" stroke-linecap="round"/>'
            '<circle cx="50" cy="20" r="3.2" fill="#FFF6E5"/>'
        )
    whiskers = "".join(
        f'<path d="M{50 + side * 6} 54L{50 + side * 18} 52M{50 + side * 6} 56L{50 + side * 17} 58" '
        f'stroke="{INK}" stroke-width=".9" stroke-linecap="round"/>'
        for side in (-1, 1)
    )
    eyes = "".join(
        f'<ellipse cx="{x}" cy="44" rx="4.6" ry="5.2" fill="#fff"/><circle cx="{x}" cy="44.5" r="2.8" fill="{INK}"/>'
        f'<circle cx="{x - 1}" cy="43.2" r="1" fill="#fff"/>'
        for x in (41, 59)
    )
    beads = ""
    if saison:
        beads = "".join(
            f'<circle cx="{34 + i * 4.6}" cy="{66 + (1.2 if i % 2 else 0)}" r="1.7" fill="{c}"/>'
            for i, c in enumerate(("#F2B630", "#2F8F83", "#E2563A", "#F2B630", "#2F8F83", "#E2563A", "#F2B630", "#2F8F83"))
        )
    return (
        # Les oreilles montent haut : on descend le tout pour centrer le visage.
        '<g transform="translate(0 15)">'
        + ears
        + f'<ellipse cx="50" cy="46" rx="22" ry="20" fill="{FUR}" stroke="{INK}" stroke-width="2"/>'
        + cap
        + f'<ellipse cx="50" cy="55" rx="11" ry="8" fill="{MUZZLE}"/>'
        '<ellipse cx="33" cy="52" rx="4" ry="2.6" fill="#E2563A" opacity=".33"/>'
        '<ellipse cx="67" cy="52" rx="4" ry="2.6" fill="#E2563A" opacity=".33"/>'
        + eyes
        + '<ellipse cx="50" cy="51.5" rx="2.6" ry="1.9" fill="#5A2E1E"/>'
        + whiskers
        + f'<path d="M45 56Q50 61 55 56" stroke="{INK}" stroke-width="1.8" fill="none" stroke-linecap="round"/>'
        + beads
        + "</g>"
    )


def fond(shape: str) -> str:
    """Fond indigo en dégradé, avec un halo clair derrière Djéli."""
    return (
        '<defs><radialGradient id="g" cx="50%" cy="42%" r="70%">'
        f'<stop offset="0" stop-color="{ACTION_LIGHT}"/><stop offset="1" stop-color="{ACTION}"/></radialGradient></defs>'
        + shape
    )


def svg(inner: str) -> str:
    return f'<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100">{inner}</svg>'


def pose(scale: float, saison: bool = False, dy: float = 0.0) -> str:
    """Djéli centré, à l'échelle [scale] du canevas."""
    off = 50 * (1 - scale)
    return f'<g transform="translate({off} {off + dy}) scale({scale})">{djeli(saison)}</g>'


def icone(saison: bool = False) -> str:
    return svg(fond('<rect width="100" height="100" rx="22" fill="url(#g)"/>') + pose(0.86, saison, 1.5))


def premier_plan() -> str:
    """Icône adaptative : Djéli dans la zone sûre (66 % du canevas), fond fourni par le système."""
    return svg(pose(0.56, dy=0.8))


def arriere_plan() -> str:
    return svg(fond('<rect width="100" height="100" fill="url(#g)"/>'))


def demarrage() -> str:
    """Écran de démarrage du système : Djéli seul, dans le disque central du canevas."""
    return svg(pose(0.5, dy=0.8))


def plein(inner_scale: float = 0.78) -> str:
    """Icône iOS : carré plein (le système arrondit les coins)."""
    return svg(fond('<rect width="100" height="100" fill="url(#g)"/>') + pose(inner_scale, dy=1.5))


def rendre(jobs: list[tuple[str, int, pathlib.Path]]) -> None:
    with tempfile.TemporaryDirectory() as tmp:
        plan = []
        for i, (markup, size, out) in enumerate(jobs):
            plan.append({"svg": markup, "taille": size, "sortie": f"{tmp}/{i}.png"})
        spec = pathlib.Path(tmp) / "travaux.json"
        spec.write_text(json.dumps(plan))
        subprocess.run(["node", str(ROOT / "outils/rendre.js"), str(spec)], check=True)
        for i, (_, _, out) in enumerate(jobs):
            out.parent.mkdir(parents=True, exist_ok=True)
            image = Image.open(f"{tmp}/{i}.png").convert("RGBA")
            if out.suffix == ".webp":
                image.save(out, "WEBP", quality=92, method=6)
            elif out.name.startswith("AppIcon"):
                flat = Image.new("RGB", image.size, ACTION)
                flat.paste(image, mask=image.split()[3])
                flat.save(out, "PNG", optimize=True)
            else:
                image.save(out, "PNG", optimize=True)


DENSITIES = {"mdpi": 1, "hdpi": 1.5, "xhdpi": 2, "xxhdpi": 3, "xxxhdpi": 4}

if __name__ == "__main__":
    jobs = []
    for name, k in DENSITIES.items():
        jobs.append((premier_plan(), round(108 * k), RES / f"mipmap-{name}/ic_launcher_foreground.webp"))
        jobs.append((demarrage(), round(288 * k), RES / f"drawable-{name}/splash_icon.webp"))
    jobs.append((plein(), 1024, IOS / "AppIcon.appiconset/AppIcon-512@2x.png"))
    for i, size in enumerate((200, 400, 600), start=1):
        jobs.append((svg(pose(0.9)), size, IOS / f"Splash.imageset/splash-{i}x.png"))
    jobs.append((icone(), 512, VITRINE / "icone-512.png"))
    jobs.append((icone(), 48, VITRINE / "icone-48.png"))
    jobs.append((icone(saison=True), 512, VITRINE / "icone-saison-512.png"))
    jobs.append((icone(saison=True), 48, VITRINE / "icone-saison-48.png"))
    rendre(jobs)
    print(f"{len(jobs)} images écrites")
