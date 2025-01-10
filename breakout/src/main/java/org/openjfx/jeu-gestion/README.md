# Jeu gestion

# Comment lancer le jeu?

Pour lancer le jeu il y a deux manières différentes de procédé:

- Sur un IDE faire run java sur le fichier Main.java
- Utiliser les commandes sur Windows CMD:

```
dir /s /B *.java > sources.txt
javac -d out @sources.txt
java -cp out main.Main
```

# Comment joué au jeu:

## Les touches:

Il faut utiliser les flèches du clavier pour se déplacer. Et pour interagir avec un élément: il faut cliquer sur lui.
En cliquant sur une case vide le joueur peut se déplacer vers cette case.

## Les intéractions:

Pour récolter une ressource, il faut être à côté d'elle et cliquer sur elle. Pour ouvrir l'inventaire du joueur il faut cliquer sur le joueur. Le bouton de sauvegarde se trouve dans cet écran. Pour faire un craft depuis l'inventaire du joueur il faut cliquer sur le craft pour le choisir et cliquer sur le bouton "fabriquer". Pour ouvrir le marché il faut cliquer sur lui en étant près de lui. 

### Ecran de paramètre:

L'écran de paramètre permet de choisir la dimension de la fenêtre de jeu. Après avoir choisi il faut quitter la fenêtre de jeu et relancer le jeu pour que les paramètres soient appliquer.
