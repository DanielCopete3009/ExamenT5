# ExamenT5
2. ¿Por qué ItemBiblioteca se ha definido como clase abstracta?
Porque actua como una plantilla 'universal' que agrupa caracteristcas en común, pero no representa ningun objeto
3. Explica por qué la relación entre Libro y Autor es composición y no herencia
La herencia crea un jerarquia entre clases padre e hijo, mientras q la composición une los objetos creados sin jerarquia
4. Indica dos ventajas de usar encapsulación en las clases del ejercicio. 
- Protección de los datos internos
- Mayor flexibilidad y control
5. ¿Por qué ConfiguracionSistema podría declararse como final? 
Se declara final para proteger las constantes del sistema y dejar claro que la clase no debe modificarse mediante herencia.
6. ¿Qué ocurriría si el atributo contador de ContadorItems no fuera estático? 
Que tendiramos que ir constantemente crear objetos y metodos cada vez que tengamos que hace una operación
7. En qué situaciones es más adecuado utilizar herencia en lugar de composición. 
Cuando una clase es un tipo especializado de la otra
8. ¿Qué métodos importantes heredan todas las clases de Object? Menciona al menos 
tres.
- toString
- Equal
- HashCode
9. Explica brevemente el polimorfismo y cómo aparece en este ejercicio
El polimorfismo es un principio de la Programación Orientada a Objetos que permite que un mismo método se comporte de manera diferente según el tipo real del objeto que lo ejecuta.

 El polimorfismo aparece de forma muy clara gracias a la clase abstracta ItemBiblioteca y sus subclases Libro y Revista .
10. . Observa el siguiente método:
- 1  ¿Qué se imprimirá? :  Imprimira Java
- 2 Explica por qué ocurre esto en Java. : Java siempre pasa los parámetros por valor