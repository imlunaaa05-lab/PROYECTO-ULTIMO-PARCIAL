# Se crea la clase Plato con sus respectivos atributos
class Plato:

    def __init__(self, id_plato, nombre, precio, categoria, disponibilidad):
        self.id_plato = id_plato
        self.nombre = nombre
        self.precio = precio
        self.categoria = categoria
        self.disponibilidad = disponibilidad

    def mostrar_info(self):
        print(f"""
ID: {self.id_plato}
Nombre: {self.nombre}
Precio: ${self.precio}
Categoría: {self.categoria}
Disponibles: {self.disponibilidad}
""")

# Se crea la clase Cliente con sus respectivos atributos
class Cliente:

    def __init__(self, id_cliente, nombre):
        self.id_cliente = id_cliente
        self.nombre = nombre

    def mostrar_info(self):
        print(f"""
ID Cliente: {self.id_cliente}
Nombre: {self.nombre}
""")

# Se crea la clase Pedido con sus respectivos atributos
class Pedido:

    def __init__(self, id_pedido, cliente):
        self.id_pedido = id_pedido
        self.cliente = cliente
        self.lista_platos = []
        self.total = 0
        self.estado = "Pendiente"

    def agregar_plato(self, plato):
        self.lista_platos.append(plato)
        self.total += plato.precio

    def mostrar_pedido(self):

        print(f"\nPedido #{self.id_pedido}")
        print(f"Cliente: {self.cliente.nombre}")
        print(f"Estado: {self.estado}")

        print("\nPlatos:")

        for plato in self.lista_platos:
            print(f"- {plato.nombre} | ${plato.precio}")

        print(f"\nTotal: ${self.total}")




class Restaurante:

    def __init__(self):
        self.platos = []
        self.clientes = []
        self.pedidos = []

    
    # CRUD PLATOS / Menu


    def agregar_plato(self, plato):
        self.platos.append(plato)

    def mostrar_menu(self):

        if not self.platos:
            print("No hay platos registrados.")
            return

        print("\n========== MENÚ ==========")

        for plato in self.platos:
            plato.mostrar_info()

    
    # CRUD CLIENTES

    def agregar_cliente(self, cliente):
        self.clientes.append(cliente)
        print("Cliente agregado correctamente.")

    def mostrar_clientes(self):

        if not self.clientes:
            print("No hay clientes registrados.")
            return

        print("\n----- CLIENTES -----")

        for cliente in self.clientes:
            cliente.mostrar_info()

    
    # CRUD PEDIDOS


    def agregar_pedido(self, pedido):
        self.pedidos.append(pedido)
        print("Pedido creado correctamente.")

    def mostrar_pedidos(self):

        if not self.pedidos:
            print("No hay pedidos registrados.")
            return

        print("\n----- PEDIDOS -----")

        for pedido in self.pedidos:
            pedido.mostrar_pedido()

    
    # Actualizacion del estado del pedido 
  

    def actualizar_estado_pedido(self, id_pedido, nuevo_estado):

        for pedido in self.pedidos:

            if pedido.id_pedido == id_pedido:
                pedido.estado = nuevo_estado
                print("Estado actualizado.")
                return

        print("Pedido no encontrado.")

    
    # Eliminacion del pedido
   

    def eliminar_pedido(self, id_pedido):

        for pedido in self.pedidos:

            if pedido.id_pedido == id_pedido:
                self.pedidos.remove(pedido)
                print("Pedido eliminado.")
                return

        print("Pedido no encontrado.")



# Main


restaurante = Restaurante()


# Creacion de platos Iniciales y el menu


plato1 = Plato(1, "Perro Caliente", 12000, "Comida Rápida", 15)
plato2 = Plato(2, "Hamburguesa", 18000, "Comida Rápida", 10)
plato3 = Plato(3, "Pizza", 25000, "Comida Italiana", 8)
plato4 = Plato(4, "Salchipapa", 15000, "Comida Rápida", 12)
plato5 = Plato(5, "Empanadas", 3000, "Entrada", 30)

restaurante.agregar_plato(plato1)
restaurante.agregar_plato(plato2)
restaurante.agregar_plato(plato3)
restaurante.agregar_plato(plato4)
restaurante.agregar_plato(plato5)

while True:

    print("\n===== RESTAURANTE =====")
    print("1. Ver menú")
    print("2. Registrar cliente")
    print("3. Ver clientes")
    print("4. Crear pedido")
    print("5. Ver pedidos")
    print("6. Actualizar estado del pedido")
    print("7. Eliminar pedido")
    print("8. Salir")

    opcion = input("Seleccione una opción: ")

   
    # Accion para ver el menu


    if opcion == "1":
        restaurante.mostrar_menu()

  
    # Accion para registrar un cliente
  
    elif opcion == "2":

        id_cliente = int(input("ID cliente: "))
        nombre = input("Nombre: ")

        cliente = Cliente(id_cliente, nombre)

        restaurante.agregar_cliente(cliente)

    
    # Accion para ver los clientes disponibles
 

    elif opcion == "3":
        restaurante.mostrar_clientes()


    # Accion para crear el pedido


    elif opcion == "4":

        id_pedido = int(input("ID pedido: "))
        id_cliente = int(input("ID del cliente: "))

        cliente_encontrado = None

        for cliente in restaurante.clientes:

            if cliente.id_cliente == id_cliente:
                cliente_encontrado = cliente
                break

        if cliente_encontrado is None:
            print("Cliente no encontrado.")
            continue

        pedido = Pedido(id_pedido, cliente_encontrado)

        while True:

            restaurante.mostrar_menu()

            id_plato = int(input("ID del plato a agregar (0 para terminar): "))

            if id_plato == 0:
                break

            for plato in restaurante.platos:

                if plato.id_plato == id_plato:
                    pedido.agregar_plato(plato)

        restaurante.agregar_pedido(pedido)

    
    # Accion para ver los pedidos
    

    elif opcion == "5":
        restaurante.mostrar_pedidos()

   
    # Accion para actualizar el estado de un pedido
   

    elif opcion == "6":

        id_pedido = int(input("ID pedido: "))
        nuevo_estado = input("Nuevo estado: ")

        restaurante.actualizar_estado_pedido(id_pedido, nuevo_estado)

   
    # Accion para eliminar un pedido
  

    elif opcion == "7":

        id_pedido = int(input("ID pedido: "))

        restaurante.eliminar_pedido(id_pedido)


    # SALIR


    elif opcion == "8":
        print("Saliendo del sistema...")
        break

    else:
        print("Opción inválida.")
