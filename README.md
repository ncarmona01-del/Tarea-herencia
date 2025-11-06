Tarea - implicancias de la herencia 

- Considere que la clase Persona es lo suficientemente abstracta para permitir representar elementos propios del dominio problema ¿Qué podría hacer para mejorar aquello?

R: Para mejorar eso se declaró una clase abstracta llamada Persona y en ella estan los atributos mas comunes de las personas como el nombre, luego se usa la herencia para crear las subclases como empleado o niño y 
se le agregan sus atributos y metodos correspondientes, de este modo no instanciamos la clase Persona sino que la usamos como base para crear subclases mas especificas pero que tambien usan los atributos de Persona.

- ¿Cómo podría en el Caso1 representar una situación más genérica para el caso de los animales?

R: Para esto se puede crear una clase abstracta Animal con los atributos y metodos comunes, y a partir de ella se crean las subclases Perro y Gato agregandoles los atributos y metodos que los diferencien.

- Si consideramos ahora que una universidad no se encuentra compuesta de carreras sino que se compone de facultades y éstas a su vez se conforman de departamentos independientes.

R: Entonces desapareceria la clase Carrera y en su lugar apareceria la clase Faculta y le sigue la clase Departamento y luego vendrian los alumnos.

- ¿Cómo cambia eso sus diagramas de clases?

R: Al principio el diagrama seria algo como esto: Universidad -> Carrera -> Estudiante Luego pasaria a ser asi: Universidad -> Facultad -> Departamento -> estudiante

- Aplicando el mismo razonamiento anterior ¿Cómo se podría generalizar el análisis hecho en el Caso2 en la clase Persona, Moto y Empresa Naviera?

R: Para generalizar lo del caso2 se crearon clases abstracto con los atributo mas comunes y luego a partir de ello se crearon las subclases correspondientes al igual que en las primeras preguntas.
