2.2.1 Méthodes sleep et yield

### 2. Pourquoi l'appel de la méthode sleep() diffère selon la classe où elle est appelée ?

Dans l'exemple de code que vous avez fourni, la méthode `sleep()` est appelée de deux manières différentes : directement via `sleep(laps / 2);` dans la classe `MyTimer` qui étend `Thread`, et via `Thread.sleep(7011);` dans la classe `TestMyTimer`.

- **Dans la classe `MyTimer`** : L'appel direct à `sleep()` est possible parce que `MyTimer` est une sous-classe de `Thread`. La méthode `sleep()` est une méthode statique de la classe `Thread`, et lorsqu'elle est appelée à l'intérieur d'une sous-classe de `Thread`, il n'est pas nécessaire de préciser le nom de la classe (`Thread.sleep()`). Cependant, l'utilisation de `Thread.sleep()` serait également valide et rendrait le code plus clair quant à son intention.

- **Dans la classe `TestMyTimer`** : Ici, l'appel à `sleep()` doit être qualifié par le nom de la classe (`Thread.sleep()`) parce que `TestMyTimer` n'est pas une sous-classe de `Thread`. Dans ce cas, l'utilisation du nom de la classe `Thread` est nécessaire pour accéder à la méthode `sleep()`.

### 3. Qu'est-ce qu'une InterruptedException ?

Une `InterruptedException` est une exception lancée en Java lorsqu'un thread est en attente, en sommeil, ou occupé à d'autres opérations de blocage, et qu'un autre thread interrompt ce thread avant ou pendant cette activité. Cela signifie généralement que le thread interrompu doit arrêter ce qu'il fait et effectuer une autre action, souvent nettoyer ou terminer son exécution.

L'interruption est un mécanisme de coopération en Java. Un thread ne peut pas forcer un autre à s'arrêter ; il peut seulement signaler l'interruption via la méthode `interrupt()`. Il appartient alors au thread ciblé de gérer cette interruption de manière appropriée, souvent en capturant l'`InterruptedException` et en répondant à l'interruption de manière ordonnée.

### 4. Quand la thread myTimer cesse-t-elle de s'exécuter ?

Dans l'exemple de code fourni, la thread `myTimer` cesse de s'exécuter lorsque le flag `shouldRun` est défini sur `false`. Cela se produit dans la classe `TestMyTimer` après que le thread principal ait dormi pendant 7011 millisecondes. Une fois que `shouldRun` est défini sur `false`, la condition de la boucle `while` dans la méthode `run()` de `MyTimer` n'est plus satisfaite, ce qui entraîne la sortie de la boucle et la fin de l'exécution de la méthode `run()`. En Java, une fois la méthode `run()` d'un thread terminée, le thread se termine également.


============================================================================
2.2.2 Méthode interrupt()

### Analyse des méthodes `interrupted()` et `interrupt()`

1. **Méthode `interrupted()` :**
   - La méthode `interrupted()` est une méthode statique de la classe `Thread` qui teste si le thread courant a été interrompu. L'aspect important de cette méthode est qu'elle efface également le statut d'interruption du thread après l'avoir vérifié. Cela signifie que si vous appelez `interrupted()` deux fois de suite, la première appel pourrait retourner `true` (si le thread a été interrompu avant l'appel), tandis que le second appel retournera `false`, sauf si le thread est à nouveau interrompu entre les deux appels.
   - Dans le contexte de `MyTimerInterrupt`, cette méthode est utilisée pour vérifier à chaque itération de la boucle `while` si le thread a été interrompu, ce qui servirait de signal pour terminer la boucle et, par conséquent, le thread.

2. **Méthode `interrupt()` :**
   - La méthode `interrupt()` est une méthode d'instance de la classe `Thread` qui sert à demander l'interruption du thread sur lequel elle est appelée. Elle ne termine pas le thread par elle-même mais définit un indicateur qui signale que le thread a été interrompu. C'est alors au code exécuté par le thread de vérifier cet indicateur (directement ou via une `InterruptedException` levée lors de l'appel à certaines méthodes bloquantes comme `sleep()`) et de décider de son comportement.
   - Dans `TestMyTimerInterrupt`, cette méthode est appelée sur l'instance de `MyTimerInterrupt` après un délai déterminé, signalant à cette instance qu'elle doit s'arrêter.

### Exécution de la classe test sans le `return` dans la méthode `run()`

Si vous commentez le `return` dans le bloc `catch` de l'exception `InterruptedException` dans `MyTimerInterrupt` et exécutez `TestMyTimerInterrupt`, le thread `myTimer` ne s'arrêtera pas immédiatement après avoir été interrompu et après avoir capturé l'`InterruptedException`. Au lieu de cela, il continuera à exécuter la prochaine itération de la boucle `while`. Cela se produit parce que l'indicatif d'interruption est effacé lorsque l'exception est levée (et capturée), et comme le `return` a été commenté, le thread ne sort pas de la méthode `run()` mais continue jusqu'à la vérification suivante de la condition de la boucle `while`. Comme `interrupted()` efface l'indicateur d'interruption, la boucle continue de s'exécuter, affichant "MyTimer: not interrupted" jusqu'à ce que le programme soit manuellement arrêté ou que le thread soit à nouveau interrompu et que la condition de la boucle `while` soit évaluée à `false`.

### Explication

Lorsqu'un thread est interrompu pendant qu'il est en sommeil ou en attente (comme c'est le cas avec `sleep(laps)` dans `MyTimerInterrupt`), une `InterruptedException` est levée pour indiquer cette interruption. Normalement, capturer cette exception et sortir de la méthode `run()` (par exemple, en utilisant `return`) est une façon courante de terminer proprement le thread. Si vous omettez le `return`, le thread ignore essentiellement l'interruption (en termes de logique de sortie) et continue son exécution, ce qui peut conduire à un comportement indésirable si le thread était censé s'arrêter en réponse à l'interruption.

=====================================================================================

2.3 Thread utilisateur et démon

### 2. Changement de `sleep(7110)` par `sleep(0)`

Si vous changez l'appel de la méthode `sleep(7110)` par `sleep(0)` dans le thread principal, voici les implications :

- **`sleep(0)` :** Cet appel met le thread en pause pour une durée très courte. Techniquement, `sleep(0)` ne garantit pas un temps de pause réel, mais indique au planificateur de threads qu'il peut reprendre l'exécution de ce thread dès que possible. Cela permet au thread courant (le thread principal, dans ce cas) de céder l'exécution aux autres threads prêts à s'exécuter.

- **Effet sur l'exécution :** Le thread principal ne sera pratiquement pas mis en pause, ce qui signifie qu'il poursuivra rapidement son exécution vers les instructions suivantes. Si `d.join()` est commenté, cela signifie que le thread principal pourrait terminer son exécution presque immédiatement après avoir démarré le thread daemon `d`. Puisque `d` est un thread daemon, le processus Java (l'application) se terminera dès que le thread principal aura terminé, potentiellement avant que le thread daemon `d` ait pu effectuer beaucoup (voire aucune) de ses itérations prévues. Cela pourrait résulter en très peu ou aucun message "DaemonThread: run x" affiché dans la sortie.

### 3. Décommenter l'instruction `d.join()`

Si vous décommentez l'instruction `d.join()` dans le thread principal, voici ce qui se passe :

- **`d.join()` :** Cette méthode fait attendre le thread courant (le thread principal) jusqu'à ce que le thread sur lequel `join()` est appelé (le thread daemon `d`, dans ce cas) termine son exécution. Cela signifie que le thread principal attendra que `d` ait terminé ses 42 itérations et s'arrête avant de poursuivre.

- **Effet sur l'exécution :** Même si `d` est un thread daemon, en utilisant `d.join()`, le thread principal s'oblige à attendre la fin de `d` avant de terminer. Cela garantit que tous les messages "DaemonThread: run x" seront affichés, car le thread principal ne terminera pas et ne permettra pas à l'application de se terminer tant que `d` n'aura pas fini de s'exécuter. En conséquence, le comportement daemon de `d` est temporairement contourné par l'attente active du thread principal pour la conclusion de `d`.

L'utilisation de `d.join()` modifie donc de manière significative le comportement de l'application : au lieu de potentiellement terminer rapidement (avec `sleep(0)` et sans `d.join()`), l'application attendra que le thread daemon ait complètement fini son travail, montrant ainsi les 42 messages de `d`, indépendamment de la durée de sommeil spécifiée dans le thread principal.