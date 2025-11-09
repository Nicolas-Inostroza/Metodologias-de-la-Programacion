# Final Reality

Final Reality is a simplified clone of the renowned game, Final Fantasy. Its main purpose is to
serve as an educational tool, teaching foundational programming concepts.

## Entidades:


Para las entidades del proyecto se tiene un **trait** llamado *IEntidad* el cual contiene los atributos en común de todas las Entidades:


- Nombre
- Defensa
- Peso

nota:(La vida no se coloca en el trait debido a ser un valor mutable por lo que utilizamos un método para obtenerla.)


Y los métodos comunes:


- getLifePoints: Getter de la vida de la entidad
- getActionBar: Getter de la barra de acción de la entidad
- addToActionBar: Método para aumentar en 5 la barra de acción de la entidad
- setActionbar: Método para colocar la barra de acción de la entidad a un número dado.
- getMaxActionbar: Getter del límite al que la barra de acción debe llegar
- attack: Método que permite a la entidad atacar.


Los primeros 4 métodos son implementados en la clase abstracta que extiende de este **trait** *Entidades*, esta es una clase que recibe 4 parametros(Nombre,Vida,Defensa
Peso) y crea una entidad. El resto de métodos serán implementados en las respectivas clases de Personaje y Enemigo debido a la diferencia entre la implementación para
cada clase.


### Personajes:


Para los personajes se tiene un **trait** llamado *IPersonaje* el cual contiene los métodos en común de los personajes que tienen que ver con las armas de estos.
- setWeapon: Método para cambiar el arma de un personaje
- getWeapon: Método para saber que arma tiene equipada el personaje


Estos métodos son implementados en la clase abstracta *Personaje* que extiende de este **trait**.


Además tenemos los Personajes Mágicos que requieren tener un parámetro extra "mana". Para esto se tiene otro **trait** IPersonajeMagico, que extiende de IPersonaje,
con el cual creamos la clase abstracta *PersonajeMagico* que extiende de este trait y de la clase Personaje con el nuevo parámetro "mana".
Finalmente se implementa el método getMana ya que el mana es un valor mutable.


### Enemigo:


Al igual que los personajes los enemigos son un tipo de entidad pero con un parámetro extra "daño", ya que no se pueden equipar armas.
Igualmente tenemos el **trait** *IEnemigo* con los diferentes métodos exclusivos de el Enemigo, los cuales son Implemetados en la clase *Enemigo* la cual extiende de
este trait.


## Equipables:

### Armas

Similar a los personajes existen dos tipos de armas, Comunes y Mágicas, pero comparten varios rasgos en común por lo que se tiene un **trait** *IArma* el cual tiene los
siguientes atributos:


- Nombre
- Daño
- Peso
- Dueño


Además de los métodos comunes:

- getOwner: Getter que devuelve el dueño actual del arma
- setOwner: Coloca un dueño al arma

// Los siguientes metodos devuelven True o False dependiendo de si el arma puede ser utilizada o no por las respectivas clases de personajes.
- acceptGuerrero
- acceptPaladin
- acceptMagoBlanco
- acceptNinja
- acceptMagoNegro
//----------------------------------//

- caster: Este metodo permite saber si con el arma se puede o no utilizar hechizos


### Hechizos:

Los PersonajesMagicos ademas de poder tener un arma a su disposicion, estos son capaces de equipar un hechizo el cual podra ser utilizado gracias a su arma magica.
Existen dos tipos de hechizos implementados los hechizos de Luz y los hechizos Oscuros, los cuales solo pueden ser utilizados por los magos blancos y negros respectivamente. 

Cada hechizo tendra los siguientes atributos predefinidos:

- Nombre //El nombre contendra un string con el nombre de cada hechizo
- Costo de mana //El costo de mana ya esta definido para cada hechizo

Y los siguientes metodos:

- acceptMagoBlanco // Este metodo nos va a devolver True o false dependiendo si el Tipo de hechizo puede o no ser utilizado por un mago blanco
- acceptMagoNegro //  Este metodo nos va a devolver True o false dependiendo si el Tipo de hechizo puede o no ser utilizado por un mago negro
- cast //  Este es el metodo que le permite al hechizo poder realizar su efecto, ya sea hacer daño, curar, etc


## Combate:


### Party:


La Party es una clase que contiene una lista de Personajes cada uno con sus atributos particulares.
La Party esta limitada a un maximo de 3 personajes.


La clase Party tiene 3 funciones definidas:
- Agregar: La cual permite agregar un Personaje a la party.
- Eliminar: La cual permite sacar a un personaje de la party
- Derrotados: La cual verifica si existe al menos 1 personaje en la party con más de 0 de vida.


### TurnSheduler:


El sistema de combate se basa en un combate por turnos donde la barra de acción de cada participante se va llenando hasta que alguno de ellos la complete, en tal caso
será su turno de realizar una acción.


Para esto se creó un administrador de turnos que contiene 2 listas, una dodnde estan todos los participantes del combate, y una segunda donde se agregan aquellos que
están listos para realizar una acción.


Como es un combate para iniciar el administrador de turnos es necesario la existencia de una *Party* de personajes y un *Enemigo* contra el que van a combatir. Si se
requiere agregar/eliminar enemigos y/o personajes a lo largo del combate es posible gracias a los métodos del administrador de turnos.


Una vez una entidad participante del combate completa su barra de acción se guardará en esta la diferencia entre la barra de acción actual y el límite que deben
completar para poder actuar.


Un ejemplo sería si la barra de acción máxima de un enemigo es de 21 y tiene una barra de acción con 20 al momento de sumar a su barra de acción ésta va a quedar en 25
superando el máximo por lo que se guardará en la barra de acción la diferencia entre estas es decir 4.


Esto se hace para, si fuera a ocurrir, el caso donde más de una entidad completara la barra de acción al mismo tiempo, así ordenamos el orden de turnos según quién
tiene más cantidad sobrante en su barra de acción.


### Ataques:
Todas las entidades tienen la opción de atacar a otra entidad y recibir daño lo que disminuye su vida. Cuando una entidad realizar daño a otra, la cantidad se define
según el daño de la entidad, que en el caso de los enemigos es el daño con el que fueron creados y en el caso de los personajes es el daño de el arma, menos la defensa
de la entidad a la cual están atacando(TotalDamage = Damage/WeaponDamage - OponentDefense).

Los Personajes Magicos son los unicos que pueden utilizar magias si tienen el arma y mana correctos para ello.Una vez se utiliza el hechizo de manera efectiva 
correspondiente el mago perdera la cantidad de mana correspondiente a la magia utilizada y el objetivo sufrira el efecto correspondiente. 

Los ataques normales y Hechizos no pueden ser realizados a cualquier entidad. Se implementaron restricciones con el fin que un Personaje no pueda ejercer un efecto 
negativo a otro personaje, ya sea inflinjir daño o colocar un efecto negativo (Veneno,Paralisis), para los enemigos la misma restriccion esta puesta evitando que un 
enemigo pueda atacar a otro.

Para evitar conflictos con los números se decidió que si la defensa del atacado es mayor al daño del atacante el daño realizado será 0, así evitando que se cure al
recibir daño negativo. Además al recibir un ataque la entidad podrá quedar con vida mínima de 0 evitando entidades con vida negativa.

A la vez se han colocado restricciones para evitar que una entidad ser seleccionada como objetivo, ya sea negativo o positivo, si esta se encuentra muerta es decir con 
vida igual a 0.


## Game Controller:

Para la realización de la interaccion entre un usuario(jugador) y el resto de entidades utilizamos el patron de diseño 
de controlador.

Para esto se crea un Controlador con el cual el usuario interactua, y el el cual lleva dentro de si todo lo necesario 
para la realización completa de todas las diferentes partes de el juego.

### Game States:
Trabajando junto con el Controlador se utilizan varios Game States los cuales permiten separar el juego en diferentes etapas.
Con un total de 8 distintos State tenemos:
- CombatState //Llegamos a este estado cuando un enemigo aparece.
- ConfigState //Este es el segundo estado al que accedemos aqui podemos ir al resto de states para configurar distintas cosas de la partida
- PlayerTurnState //Cuando una pelea es iniciada cada personaje tendra su turno donde podra seleccionar una accion arealizar
- WanderState //Este es el estado donde el usuario se "movera" por el mapa en busca de la salido y donde puede aparecer un enemigo con el que pelear
- WeaponState //En este State el usuario puede modificar todo tipo de equipamiento (Armas o Hechizos)
- PartyState // En este estado el usuario puede modificar su party de personajes.
- StartState // Estado inicial del juego aqui se da la bienvenida al juego.
- EndState //Estado final del juego donde este termina ya sea en victoria o derrota.

Con estos estados podemos lograr separar el juego en varias etapas para poder realizar las acciones especificas de estas.

Se adjunta un esquema sobre la relación entre ellas.

![Esquema de estados](memes.png)

This project is licensed under the
[Creative Commons Attribution 4.0 International License](https://creativecommons.org/licenses/by/4.0/).
