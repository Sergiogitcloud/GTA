import random

# Listas de opciones
nombres = ["Alex", "Sam", "Lucía", "Diego", "Marta", "Jules", "Elena", "Carlos"]
lugares = ["en la biblioteca", "en el laboratorio", "en clase de programación", "en la cafetería", "en el aula de robótica", "en la sala de videojuegos"]
acciones = [
    "rompió el código justo antes de entregarlo",
    "olvidó hacer el commit en GitHub",
    "descubrió un bug a las 3 de la mañana",
    "logró compilar a la primera (milagro)",
    "confundió Python con Java durante el examen",
    "perdió todos los archivos de su proyecto",
    "hizo un pull request sin revisar nada"
]
emociones = ["feliz 😄", "frustrado 😖", "sorprendido 😲", "desesperado 😩", "emocionado 🤩", "confundido 🤔"]

# Solicitar nombre al usuario
usuario = input("Introduce tu nombre (o deja vacío para usar uno aleatorio): ").strip()

def generar_historia():
    """Genera una historia aleatoria de estudiante de informática."""
    nombre = usuario if usuario else random.choice(nombres)
    lugar = random.choice(lugares)
    accion = random.choice(acciones)
    emocion = random.choice(emociones)
    return f"📚 {nombre} estaba {lugar}, se sentía {emocion} y {accion}.\n"

def guardar_resultados(historias, archivo="historias.txt"):
    """Guarda las historias en un archivo de texto."""
    with open(archivo, "w", encoding="utf-8") as f:
        for historia in historias:
            f.write(historia + "\n")
    print(f"✅ Historias guardadas en '{archivo}'")

# Generar 3 historias
historias = [generar_historia() for _ in range(3)]

# Mostrar las historias con separadores visuales
print("\n🎓 Historias de estudiantes de informática 🎓\n")
for i, historia in enumerate(historias, 1):
    print(f"--- Historia {i} ---")
    print(historia)

# Preguntar al usuario si quiere guardar las historias
guardar = input("¿Quieres guardar estas historias en un archivo? (s/n): ").lower()
if guardar == "s":
    guardar_resultados(historias)