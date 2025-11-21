Nombre="Sergio"
Contraseña="Oficial"

Nombre_usuario=input("Introduce el nombre de usuario : ")
Contraseña_usuario=input("Introduce tu contraseña : ")
intentos=0



while (intentos<3):
    if Nombre_usuario==Nombre and Contraseña_usuario==Contraseña :
        print("El nombre y el usuario es correcto")
        break
    else:
        
        print("ERROR,el usuario o la contreseña es incorrecto")
        print(f"te quedan {intentos} intentos")
        Nombre_usuario=input("Introduce el nombre de usuario : ")
        Contraseña_usuario=input("Introduce tu contraseña : ")
        intentos-=1

        
