# FH-LTR 2016 — Canonical Agent Specification

Generated directly from your handwritten strokes in FH-LTR 2016 Glyph Studio.

- **Script Type**: Left-to-right Abugida (consonant + vowel mark above; vowels never stack)
- **Grid**: `100x100` viewBox, diacritic zone `y=6..24`, consonant zone `y=34..86`, stroke width `6`
- **Word-Initial Vowels (AIUEO)**: Any vowel at the start of a word emits its full consonant-sized glyph (`s_a_init` U+E037, `s_i_init` U+E038, `s_u_init` U+E035, `s_e_init` U+E036, `s_o_init` U+E000).
- **Vowel Attachment**: A vowel immediately after a consonant attaches above it as a combining mark (`v_a`–`v_u`, `U+E030`–`U+E034`).
- **No Vowel Stacking**: Vowels never stack on another vowel. When a vowel follows an existing vowel (a combining mark or a full-size initial-vowel glyph), it cannot attach as a combining mark and instead emits its full-size initial-vowel glyph. Examples: `b + a + i` → `c_b + v_a + s_i_init`; `a + i` → `s_a_init + s_i_init`; `i + a` → `s_i_init + s_a_init`.
- **Digraph**: `n + g` → `c_ng` (`U+E015`)
- **Punctuation**: `.` → `p_period` (`U+E040`), `,` → `p_comma` (`U+E041`)

## Glyph Registry

| Latin | ID | PUA Code | Status | SVG |
| :--- | :--- | :--- | :--- | :--- |
| `B` | `c_b` | `U+E001` | Starter | `glyphs/c_b.svg` |
| `C` | `c_c` | `U+E002` | Starter | `glyphs/c_c.svg` |
| `D` | `c_d` | `U+E003` | Starter | `glyphs/c_d.svg` |
| `F` | `c_f` | `U+E004` | Hand-drawn | `glyphs/c_f.svg` |
| `G` | `c_g` | `U+E006` | Starter | `glyphs/c_g.svg` |
| `H` | `c_h` | `U+E007` | Hand-drawn | `glyphs/c_h.svg` |
| `J` | `c_j` | `U+E008` | Starter | `glyphs/c_j.svg` |
| `K` | `c_k` | `U+E00A` | Hand-drawn | `glyphs/c_k.svg` |
| `L` | `c_l` | `U+E00B` | Hand-drawn | `glyphs/c_l.svg` |
| `M` | `c_m` | `U+E00C` | Hand-drawn | `glyphs/c_m.svg` |
| `N` | `c_n` | `U+E00D` | Starter | `glyphs/c_n.svg` |
| `NG` | `c_ng` | `U+E015` | Starter | `glyphs/c_ng.svg` |
| `P` | `c_p` | `U+E00E` | Starter | `glyphs/c_p.svg` |
| `Q` | `c_q` | `U+E00F` | Hand-drawn | `glyphs/c_q.svg` |
| `R` | `c_r` | `U+E010` | Starter | `glyphs/c_r.svg` |
| `S` | `c_s` | `U+E011` | Hand-drawn | `glyphs/c_s.svg` |
| `T` | `c_t` | `U+E012` | Hand-drawn | `glyphs/c_t.svg` |
| `V` | `c_v` | `U+E013` | Hand-drawn | `glyphs/c_v.svg` |
| `W` | `c_w` | `U+E014` | Hand-drawn | `glyphs/c_w.svg` |
| `X` | `c_x` | `U+E016` | Hand-drawn | `glyphs/c_x.svg` |
| `Y` | `c_y` | `U+E017` | Starter | `glyphs/c_y.svg` |
| `Z` | `c_z` | `U+E018` | Starter | `glyphs/c_z.svg` |
| `a` | `v_a` | `U+E030` | Starter | `glyphs/v_a.svg` |
| `e` | `v_e` | `U+E031` | Starter | `glyphs/v_e.svg` |
| `i` | `v_i` | `U+E032` | Starter | `glyphs/v_i.svg` |
| `o` | `v_o` | `U+E033` | Starter | `glyphs/v_o.svg` |
| `u` | `v_u` | `U+E034` | Starter | `glyphs/v_u.svg` |
| `.` | `p_period` | `U+E040` | Starter | `glyphs/p_period.svg` |
| `,` | `p_comma` | `U+E041` | Starter | `glyphs/p_comma.svg` |
| `A` | `s_a_init` | `U+E037` | Starter | `glyphs/s_a_init.svg` |
| `I` | `s_i_init` | `U+E038` | Hand-drawn | `glyphs/s_i_init.svg` |
| `U` | `s_u_init` | `U+E035` | Starter | `glyphs/s_u_init.svg` |
| `E` | `s_e_init` | `U+E036` | Starter | `glyphs/s_e_init.svg` |
| `O` | `s_o_init` | `U+E000` | Starter | `glyphs/s_o_init.svg` |
