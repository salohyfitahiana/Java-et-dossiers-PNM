mots ='FLORES NOIRCIR FORGES COFFRET CLAPET ASTRILD CREPES POIGNET HANSES POULAIN'
a = 0
b = len(mots)
toto=''
for i in range(0, int(len(mots)/2)):
    if (mots[i]==' '):
        toto = toto + mots[abs(a-b)]
    a = a + 1