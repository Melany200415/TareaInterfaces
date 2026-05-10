# TareaInterfaces

# Escuela Politécnica Nacional
Nombre: Melany Brillith Perugachi Toapanta
Asignatura: Programación Orientada a Objetos
Fecha: Mayo 2026

# Descripción:
# Ejercicio 1 - Figuras 
El sistema fue creado a partir de una clase abstracta llamada Figura, la cual define los atributos y comportamientos generales compartidos por todas las figuras geométricas. Las clases Circulo, Rectangulo y TrianguloRectangulo heredan de esta clase e implementan sus propias fórmulas para calcular el área y el perímetro utilizando herencia y sobrescritura de métodos con @Override. En el método main, se emplea un arreglo de tipo Figura[] para recorrer distintos objetos y ejecutar el método describir(), evidenciando el uso del polimorfismo y permitiendo un código más organizado, reutilizable y fácil de mantener.
 # Ejercicio 2 - Empleados 
 El sistema se construyó utilizando una clase abstracta denominada Empleado, encargada de definir los atributos y métodos comunes para todos los empleados. Gracias a la herencia y al polimorfismo, cada tipo de empleado implementa su propia lógica para calcular el salario. Además, se añadió la interfaz Bonificable con el propósito de asignar bonos únicamente a ciertos empleados. Dentro del método main, se utiliza instanceof para identificar los objetos que pueden recibir bonificaciones, manteniendo así una estructura flexible, clara y reutilizable.
