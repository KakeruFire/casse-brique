# Conduite de Projet - COOKING BRICK

### Nom 
COOKING BRICK!

### Description 
Cooking Brick est une version modernisée du jeu classique de casse-brique. Il existe plusieurs modes de jeu :

  1. Le mode classique vous met au défi de détruire toutes les briques d’un niveau. 
  2. Dans le mode fun, des power-ups viennent dynamiser la partie : certains vous aideront, tandis que d'autres compliqueront votre tâche. 
  3. Un mode Bossfight propose deux phases palpitantes : détruisez les briques qui protègent le boss, puis esquivez ses projectiles pour l’atteindre et le vaincre. 
  4. Enfin, un mode multijoueur qui permet à deux joueurs de s'affronter dans des parties intenses et compétitives contre la montre.

### Visuel


### Installation 
Avoir une version de Java 11 ou supérieur. Avoir les librairies nécessaires pour JavaFX (compatible avec la même version de JDK).

Pour lancer le jeu depuis le terminal, veuillez vous rendre au niveau du dossier breakout et lancez la commande 


```bash
./gradlew run
```

### Utilisation
Voici les fonctionnalités principales du jeu :

#### Mode Classique :

  - Dans ce mode de jeu, on reprend les mécaniques traditionnelles du casse-brique avec une balle et des briques qu'il faudrait casser, à noter que les briques sont de résistances différentes . La plateforme bouge a l'aide des touches directionnelle du clavier. La partie s'achève lorsque le joueur détruit toutes les briques du niveau. Il a trois vies en début des niveaux, au bout de trois vies perdues, la partie est terminée et le joueur a perdu.

#### Mode Fun :

  - Ce mode de jeu ne présente plus uniquement des briques à casser, mais introduit des power-ups à collecter à l’aide de la plateforme, dont l'effet pour certains est actif pour 10 secondes. Le but du jeu est le même : détruire toutes les briques du niveau : 
    Bonus : simplifie le jeu, comme l’agrandissement de la plateforme ou l’ajout d’une vie.
    Malus : complexifie la partie, comme une bombe qui fait perdre une vie ou le rapetissement de la plateforme.
    Power-up mystère : un point d’interrogation déclenchant un effet aléatoire parmi les bonus ou les malus.

  - Le finalFlash est une attaque spéciale qui se recharge à chaque impact avec une brique cassable, la progress bar se remplit progressivement, ensuite, il faut lancer le finalFlash avec la touche C du clavier, l'attaque spéciale réduit instantanément la résistance des briques sur sa trajectoire. 

#### Mode HARDCORE :
  - Dans ce mode de jeu, le joueur est confronté à un combat de boss qui se fait en deux phases :
  
    1. Phase 1 :

        - Le but est de détruire la ligne de défense du boss qui est des briques de niveaux de résistances différentes, afin de l'atteindre directement. Cependant, une plateforme complique la tache du joueur puisqu'elle bouge en fonction des mouvements de la balle.

        - Une fois que l'ensemble des briques de défense du boss est cassé, le boss devient vulnérable, chaque coup de balle le visant réduit ses points de vie jusqu'à l'assommer.

    2. Phase 2 :
        - Le but de cette phase est d'esquiver les attaques des pâtisseries :

        - Dans un premier temps, le joueur incarne un gâteau et doit se protéger des projectiles qui sont envoyés vers lui par des ennemis sous la forme d'éclair au chocolat et de tasse de thé. Le joueur peut éliminer ces ennemis grâce aux projectiles qu'il envoie en tant constant depuis son gâteau. S'il est touché par un projectile ennemi, il perdu une vie et au bout de trois vies, la partie est terminé. Le joueur peut passer à la phase de combat final s'il réussit à survivre aux attaques ennemies.

        - Une fois passer à la dernière étape, le joueur a pour objectif de détruire un gâteau démoniaque qui envoie des tirs de laser et des projectiles sur lui, il doit pouvoir le viser pour l'affaiblir jusqu'à ce que le gâteau n'ait plus de vie.

### Mode Multi-Joueur :

Le mode de jeu multi-Joueur permet à 2 joueurs de s'affronter l'un contre l'autre tandis qu'un chronomètre de 5 minutes est déclenché.

Le joueur 1 qui déplace sa plateforme a l'aide des touches haut et bas du clavier, a pour but de détruire les briques bleues de son adversaire tandis que le joueur 2 qui bouge sa plateforme vers le haut avec la touche S et vers le bas avec la touche Z doit détruire les briques rouges.

- Deux cas de figure mettent fin à la partie :

  1. Un des 2 joueurs a cassé toutes les briques du deuxième joueur avant la fin du chrono, il gagne la partie et le menu de victoire est affiché.

  2. Le temps du chrono s'est écoulé, le joueur ayant cassé le plus de brique remporte la partie, dans le cas d'une égalité aucun des deux joueurs n'a gagne un rematch est proposer dans le menu.

### Fonctionnalités implémentées pour une expérience de jeu inoubliable :

  1. Musique immersive : Des musiques personnalisées sont intégrées, adaptées aux différents niveaux de jeu et aux menus.

  2. Bruitages dynamiques : Chaque action est accompagnée d'effets sonores : collisions avec une brique, perte de vie, activation de power-ups, lancement de projectiles dans la phase 2 du bossfight, etc.

  3. Sauvegarde des scores : Les scores de chaque niveau sont enregistrés, permettant d'afficher le meilleur score (highscore) pour chaque niveau.

  4. Trajectoire dynamique de la balle : La trajectoire de la balle change en fonction de la zone de collision avec la plateforme, rendant le jeu plus stratégique.

  5. Vies du joueur : Le joueur commence avec 3 vies disponibles dès le départ.

  6. Briques résistantes : Les briques ont différentes résistances, ajoutant une variété de défis au gameplay.

  7. Power-ups variés : Le jeu comprend 5 power-ups différents qui modifient la manière de jouer, certains apportant des avantages, d'autres augmentant la difficulté.

  8. Final Flash : Une attaque spéciale unique qui se déclenche une fois la barre de progression remplie, réduisant instantanément la résistance d’une brique.

  9. Bossfight en deux phases :
      - Phase 1 : Détruisez les briques qui protègent le boss.
      
      - Phase 2 : Esquivez les projectiles du boss pour l’atteindre et le vaincre.

  10. Plateforme IA dans le Bossfight : Une plateforme contrôlée par l’IA intervient pour ajouter de la difficulté et de la stratégie au combat.
  
  11. Mode Multijoueur : Permet à deux joueurs de s’affronter dans des parties compétitives et intenses.

  ### Auteurs et Remerciements :

  DAI Elias

  IBRIR Mohamed  

  HOUAT Ouahid  

  KHATIRI Mohamed

  LIN Catherine
  
  YOUNAN Marc

