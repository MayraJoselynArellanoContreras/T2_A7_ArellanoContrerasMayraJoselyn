class Fecha:
    def __init__(self, dia, mes, año):
        self.dia = dia
        self.mes = mes
        self.año = año
    
    def es_despues_de(self, otra_fecha):
        if self.año > otra_fecha.año:
            return True
        if self.año < otra_fecha.año:
            return False
        if self.mes > otra_fecha.mes:
            return True
        if self.mes < otra_fecha.mes:
            return False
        return self.dia > otra_fecha.dia
    
    def __str__(self):
        return f"{self.dia}/{self.mes}/{self.año}"

class Alumno:
    def __init__(self, nombre, edad, carrera, fecha_inscripcion):
        self.nombre = nombre
        self.edad = edad
        self.carrera = carrera
        self.fecha_inscripcion = fecha_inscripcion
    
    def __str__(self):
        return f"{self.nombre} - {self.edad} años - {self.carrera} - {self.fecha_inscripcion}"

class Registro:
    def __init__(self):
        self.alumnos = {}
        self.contador_id = 1
    
    def agregar_alumno(self, alumno):
        self.alumnos[self.contador_id] = alumno
        self.contador_id += 1
    
    def vaciar_registro(self):
        self.alumnos.clear()
        self.contador_id = 1
    
    def mostrar_por_carrera(self, carrera):
        print(f"\nAlumnos de {carrera}:")
        encontrado = False
        for alumno in self.alumnos.values():
            if alumno.carrera == carrera:
                print(f"• {alumno}")
                encontrado = True
        if not encontrado:
            print("No hay alumnos en esta carrera")
    
    def calcular_promedio_edades(self):
        if not self.alumnos:
            print("No hay alumnos registrados")
            return
        
        suma = sum(alumno.edad for alumno in self.alumnos.values())
        promedio = suma / len(self.alumnos)
        print(f"\nPromedio de edades: {promedio:.1f}")
    
    def mostrar_despues_de_fecha(self, fecha_limite):
        print(f"\nAlumnos inscritos después del {fecha_limite}:")
        encontrado = False
        for alumno in self.alumnos.values():
            if alumno.fecha_inscripcion.es_despues_de(fecha_limite):
                print(f"• {alumno}")
                encontrado = True
        if not encontrado:
            print("No hay alumnos después de esta fecha")
    
    def esta_vacio(self):
        return len(self.alumnos) == 0

class LlenarLista:
    def __init__(self, registro):
        self.registro = registro
    
    def llenar(self):
        for i in range(5):
            print(f"\n--- Alumno {i + 1} ---")
            
            # Leer nombre
            nombre = input("Nombre: ")
            
            # Leer edad
            while True:
                try:
                    edad = int(input("Edad: "))
                    break
                except ValueError:
                    print("Por favor ingrese un número válido")
            
            # Leer carrera
            print("Carreras: 1)ISC 2)IIA 3)IM 4)LA 5)CP")
            while True:
                try:
                    carrera_op = int(input("Carrera (1-5): "))
                    if 1 <= carrera_op <= 5:
                        break
                    else:
                        print("Seleccione una opción entre 1 y 5")
                except ValueError:
                    print("Por favor ingrese un número válido")
            
            carreras = {1: "ISC", 2: "IIA", 3: "IM", 4: "LA", 5: "CP"}
            carrera = carreras.get(carrera_op, "ISC")
            
            # Leer fecha
            print("Fecha de inscripción (ingrese por separado):")
            while True:
                try:
                    dia = int(input("Día (solo el número): "))
                    mes = int(input("Mes (solo el número): "))
                    año = int(input("Año (solo el número): "))
                    break
                except ValueError:
                    print("Por favor ingrese números válidos")
            
            fecha = Fecha(dia, mes, año)
            alumno = Alumno(nombre, edad, carrera, fecha)
            self.registro.agregar_alumno(alumno)
            
            print(f"Alumno registrado: {nombre}")
        
        print("\n¡5 alumnos registrados exitosamente!")

class MostrarPorCarrera:
    def __init__(self, registro):
        self.registro = registro
    
    def mostrar(self):
        if self.registro.esta_vacio():
            print("\nNo hay alumnos registrados")
            return
        
        print("\nCarreras: 1)ISC 2)IIA 3)IM 4)LA 5)CP")
        while True:
            try:
                carrera_seleccionada = int(input("Seleccione carrera: "))
                if 1 <= carrera_seleccionada <= 5:
                    break
                else:
                    print("Seleccione una opción entre 1 y 5")
            except ValueError:
                print("Por favor ingrese un número válido")
        
        carreras = {1: "ISC", 2: "IIA", 3: "IM", 4: "LA", 5: "CP"}
        carrera = carreras.get(carrera_seleccionada, "ISC")
        self.registro.mostrar_por_carrera(carrera)

def main():
    registro = Registro()
    
    while True:
        print("\n=== REGISTRO DE ALUMNOS ===")
        print("1) Llenar lista con 5 alumnos")
        print("2) Vaciar lista")
        print("3) Mostrar alumnos por carrera")
        print("4) Calcular promedio de edades")
        print("5) Mostrar alumnos después del 10/08/2016")
        print("6) Salir")
        
        try:
            opcion = int(input("Seleccione opción: "))
        except ValueError:
            print("Por favor ingrese un número válido")
            continue
        
        if opcion == 1:
            llenar = LlenarLista(registro)
            llenar.llenar()
        
        elif opcion == 2:
            registro.vaciar_registro()
            print("\nLista vaciada exitosamente")
        
        elif opcion == 3:
            mostrar = MostrarPorCarrera(registro)
            mostrar.mostrar()
        
        elif opcion == 4:
            registro.calcular_promedio_edades()
        
        elif opcion == 5:
            fecha_limite = Fecha(10, 8, 2016)
            registro.mostrar_despues_de_fecha(fecha_limite)
        
        elif opcion == 6:
            print("Saliendo del programa...")
            break
        
        else:
            print("Opción no válida")

if __name__ == "__main__":
    main()