from PIL import Image, ImageDraw, ImageFont, ImageFilter
import os, random
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
FONT = os.path.join(ROOT, 'assets/fonts/bodoni_moda_normal_500.ttf')
RES = os.path.join(ROOT, 'app/src/main/res')
LIMESTONE = (242, 239, 232, 255)
INK = (17, 17, 17, 255)

def bg(size, vignette=True):
    im = Image.new('RGBA', (size, size), LIMESTONE)
    if vignette:
        # very subtle warm light, top-left
        light = Image.new('L', (size, size), 0)
        d = ImageDraw.Draw(light)
        d.ellipse([-size*0.5, -size*0.55, size*1.05, size*0.85], fill=26)
        light = light.filter(ImageFilter.GaussianBlur(size*0.18))
        im = Image.composite(Image.new('RGBA', (size, size), (252, 249, 242, 255)), im, light)
        # grain
        noise = Image.effect_noise((size, size), 9).convert('L')
        grain = Image.new('RGBA', (size, size), (30, 26, 20, 255))
        grain.putalpha(noise.point(lambda v: int(v * 0.045)))
        im = Image.alpha_composite(im, grain)
    return im

def fitted_font(text, box_width, max_size=2000):
    probe = ImageFont.truetype(FONT, 100)
    d = ImageDraw.Draw(Image.new('RGBA', (10, 10)))
    w = d.textlength(text, font=probe)
    size = int(100 * box_width / w)
    return ImageFont.truetype(FONT, size)

def draw_mark(im, text, target_w_frac, dy=0.0, color=INK):
    W, H = im.size
    f = fitted_font(text, W * target_w_frac)
    d = ImageDraw.Draw(im)
    b = d.textbbox((0, 0), text, font=f)
    tw, th = b[2]-b[0], b[3]-b[1]
    x = (W - tw) / 2 - b[0]
    y = (H - th) / 2 - b[1] + dy * H
    d.text((x, y), text, font=f, fill=color)
    return im

def save(im, path, size):
    im = im.convert('RGBA').resize((size, size), Image.LANCZOS)
    im.save(path, optimize=True)

os.makedirs(os.path.join(ROOT, 'assets/icon/final'), exist_ok=True)
# master square icon
master = bg(2048)
draw_mark(master, 'Wt', 0.62)
master.save(os.path.join(ROOT, 'assets/icon/final/writeti-icon-1024.png'))
save(master, os.path.join(ROOT, 'assets/icon/final/writeti-icon-1024.png'), 1024)
# adaptive foreground: transparent, mark 40% of 432 => 60% of visible 72dp safe area
fg = Image.new('RGBA', (1728, 1728), (0, 0, 0, 0))
draw_mark(fg, 'Wt', 0.40, color=INK)
# monochrome with solid black
mono = Image.new('RGBA', (1728, 1728), (0, 0, 0, 0))
draw_mark(mono, 'Wt', 0.40, color=(0, 0, 0, 255))

dens = {'mdpi': (48, 1), 'hdpi': (72, 1.5), 'xhdpi': (96, 2), 'xxhdpi': (144, 3), 'xxxhdpi': (192, 4)}
for name, (px, scale) in dens.items():
    ddir = os.path.join(RES, f'mipmap-{name}')
    os.makedirs(ddir, exist_ok=True)
    save(master, os.path.join(ddir, 'ic_launcher.png'), px)
    # round legacy: limestone circle, letters 52% of circle
    rnd = Image.new('RGBA', (2048, 2048), (0, 0, 0, 0))
    d = ImageDraw.Draw(rnd)
    d.ellipse([16, 16, 2032, 2032], fill=LIMESTONE)
    inner = bg(2000, vignette=True)
    mask = Image.new('L', (2000, 2000), 0)
    ImageDraw.Draw(mask).ellipse([0, 0, 1999, 1999], fill=255)
    rnd.paste(inner, (24, 24), mask)
    draw_mark(rnd, 'Wt', 0.52)
    save(rnd, os.path.join(ddir, 'ic_launcher_round.png'), px)
    # adaptive foreground and monochrome (432 base)
    save(fg, os.path.join(ddir, 'ic_launcher_foreground.png'), int(432 * scale / 4) if False else int(px * 108 / 48))
    save(mono, os.path.join(ddir, 'ic_launcher_monochrome.png'), int(px * 108 / 48))

# previews: circle and squircle masks at 192
prev = Image.new('RGBA', (840, 240), (255,255,255,255))
comp = Image.new('RGBA', (2048, 2048), LIMESTONE)
comp.alpha_composite(fg.resize((2048,2048), Image.LANCZOS))
for i, (mask_kind, size) in enumerate([('circle', 192), ('squircle', 192), ('circle', 48), ('squircle', 48)]):
    tile = comp.resize((size, size), Image.LANCZOS)
    m = Image.new('L', (size*4, size*4), 0)
    md = ImageDraw.Draw(m)
    if mask_kind == 'circle':
        md.ellipse([0,0,size*4-1,size*4-1], fill=255)
    else:
        md.rounded_rectangle([0,0,size*4-1,size*4-1], radius=size*1.1, fill=255)
    m = m.resize((size,size), Image.LANCZOS)
    out = Image.new('RGBA', (size,size), (0,0,0,0))
    out.paste(tile, (0,0), m)
    prev.alpha_composite(out, (30 + i*200, 24))
prev.save(os.path.join(ROOT, 'assets/icon/final/preview.png'))
print('icons saved')
