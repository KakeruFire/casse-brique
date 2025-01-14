# Comment choisir qu'elle phase lancer?

Pour cela il faut modifier la méthode bossShot(GraphicsContext gc) qui se trouve à la ligne 417
Il y a 3 blocs conditionnels. Chacun sont une condition pour jouer l'une des phases:

- Le if est pour la phase 2. C'est quand la vie du boss arrive au 2ème tier.
- Le  else if c'est pour la phase 1. C'est quand la vie du boss n'est pas arrivé au deuxième tier
- Le else c'est pour la phase 3. C'est quand le boss est au tier de sa vie.

Les méthodes jouant les phases ont des noms simples : phase1, phase2 et phase3. Elles permettent de lancer la phase correspondante quand on les appelle. Par exemple, si on veut jouer que la phase 1, on retire tous et on met: phase1(). Rien de plus simple.