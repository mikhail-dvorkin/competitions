package marathons.atcoder.ahc66_macroController;
/*
tests=10
493.2	no macro, consequential
272.1	F*
246.2	(F*)(L|R)\1
233.5	F*(L|R)F*
195.9	travelling salesman: greedy
tests=100
234.22
233.12	record macro on first usage, not in the beginning
226.59	F*(L|R)F*(R|L)?
220.9	F*(L|R)F*(R|L)?F?
217.56	best cases of Hungarian heuristics for traveling salesman
211.63	Hungarian heuristics plus greedy resolving of cycles
209.29	F*(L|R)F*(R|L)F*, goodLength by 128 samples, then goodLength±1	→ 11214, 40336M, 263rd
209.19	goodLength±2
204.95	F*(L|R)F*(R|L)F*(L|R)
203.8	F*(L|R)F*(R|L)F*(L|R)F?
203.12	F*(L|R)F*(R|L)F*(L|R)F{0,2}
202.3	F{0,2}(L|R)F*(R|L)F*(L|R)F{0,2}
202.29	F{0,1}(L|R)F*(R|L)F*(L|R)F{0,1}
201.74	maxLen = n+1
201.32	maxLen = n+5	→ 10771, 41898M, 265th→205th
201.02	maxLen = n+4, bugfix
200.85	bugfix: F{0,1}	(L|R)F+(R|L)F+(L|R)F{0,1}
200.8	bugfix
200.72	F{0,2}(L|R)F+(R|L)F+(L|R)F{0,2}, left F + right F <= 2	→ 10781, 41833M, 205th→207th
200.56	goodLength by 256 samples	→ 10782, 41432M, 210th→210th
200.45	only odd number of LRs	→ 10730, 41751M, 210th→210th, prelim 215th
 */
