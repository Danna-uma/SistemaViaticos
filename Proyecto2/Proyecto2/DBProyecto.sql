-- Creación base de datos
Create Database ControlViaticos
Use ControlViaticos

-- Tablas

-- Almacena los usuarios que pueden acceder al sistema
Create Table Usuario (
    idUsuario       Integer         Not Null Primary Key,
    Identificacion  Varchar(25)     Not Null,
    NombreCompleto  Varchar(100)    Not Null,
    NombreUsuario   Varchar(50)     Not Null,
    Clave           Varchar(50)     Not Null,
    TipoUsuario     Varchar(20)     Not Null,
    Estado          Bit             Not Null
)

Select * From Usuario
-- Usuario administrador por defecto del sistema
Insert Into Usuario Values (1, '000000000', 'Administrador', 'admin', 'admin123', 'Administrador', 1)

-- Almacena los empleados que pueden recibir viáticos
Create Table Empleado (
    idEmpleado  Integer         Not Null Primary Key,
    Cedula      Varchar(20)     Not Null,
    Nombre      Varchar(50)     Not Null,
    Apellido1   Varchar(50)     Not Null,
    Apellido2   Varchar(50)     Not Null,
    Telefono    Varchar(20)     Not Null,
    Direccion   Varchar(200)    Not Null,
    Estado      Bit             Not Null
)
Select * From Empleado

-- Almacena los tipos de viático disponibles con su monto
Create Table Viatico (
    idViatico   Integer         Not Null Primary Key,
    Nombre      Varchar(50)     Not Null,
    Monto       Decimal(10,2)   Not Null,
    Estado      Bit             Not Null
)
Select * From Viatico

-- Viáticos iniciales requeridos por el sistema
Insert Into Viatico Values (1, 'Desayuno', 3000, 1)
Insert Into Viatico Values (2, 'Almuerzo', 5000, 1)
Insert Into Viatico Values (3, 'Cena', 5000, 1)

-- Registra las liquidaciones de viáticos asignadas a empleados
Create Table Liquidacion (
    idLiquidacion   Integer         Not Null Primary Key,
    idEmpleado      Integer         Not Null,
    FechaInicial    Date            Not Null,
    FechaFinal      Date            Not Null,
    HoraSalida      Varchar(10)     Not Null,
    HoraLlegada     Varchar(10)     Not Null,
    Justificacion   Varchar(300)    Not Null,
    MontoTotal      Decimal(10,2)   Not Null,

    Constraint FK_Liquidacion_Empleado Foreign Key (idEmpleado) References Empleado(idEmpleado)
)
Select * From Liquidacion

-- Tabla detalle que relaciona cada liquidación con sus viáticos aplicados
Create Table DetalleLiquidacion (
    idLiquidacion   Integer         Not Null,
    idViatico       Integer         Not Null,
    Monto           Decimal(10,2)   Not Null,

    Primary Key (idLiquidacion, idViatico),

    Constraint FK_Detalle_Liquidacion Foreign Key (idLiquidacion) References Liquidacion(idLiquidacion),
    Constraint FK_Detalle_Viatico Foreign Key (idViatico) References Viatico(idViatico)
)
Select * From DetalleLiquidacion

-- Registra automáticamente las operaciones realizadas por cada usuario mediante triggers
Create Table Bitacora (
    idBitacora  Integer         Not Null Identity(1,1) Primary Key,
    idUsuario   Integer         Not Null,
    Fecha       Date            Not Null,
    Seccion     Varchar(50)     Not Null,
    Movimiento  Varchar(200)    Not Null,

    Constraint FK_Bitacora_Usuario Foreign Key (idUsuario) References Usuario(idUsuario)
)
Select * From Bitacora

-- Tabla que almacena el usuario activo de la sesión actual
Create Table SesionActiva (
    idUsuario Integer Not Null Primary Key
)
Select * From SesionActiva

--Usuario en sesión activa
Insert Into SesionActiva Values (1)

-- Triggers

-- Registra automáticamente en bitácora las operaciones sobre la tabla Empleado

-- Trigger Insert Empleado 
Create Trigger InsertEmpleado
On Empleado
After Insert
As
Begin
    Insert Into Bitacora(idUsuario, Fecha, Seccion, Movimiento)
    Select S.idUsuario, GETDATE(), 'Empleado',
           'Insercion de empleado: ' + I.Nombre + ' ' + I.Apellido1
    From SesionActiva S, inserted I
End
Go

-- Trigger Update Empleado
Create Trigger UpdateEmpleado
On Empleado
After Update
As
Begin
    Insert Into Bitacora(idUsuario, Fecha, Seccion, Movimiento)
    Select S.idUsuario, GETDATE(), 'Empleado',
           'Modificacion de empleado: ' + I.Nombre + ' ' + I.Apellido1
    From SesionActiva S, inserted I
End
Go

-- Trigger Delete Empleado
Create Trigger DeleteEmpleado
On Empleado
After Delete
As
Begin
    Insert Into Bitacora(idUsuario, Fecha, Seccion, Movimiento)
    Select S.idUsuario, GETDATE(), 'Empleado',
           'Eliminacion de empleado: ' + D.Nombre + ' ' + D.Apellido1
    From SesionActiva S, deleted D
End
Go

-- Registra automáticamente en bitácora las operaciones sobre la tabla Usuario

-- Trigger Insert Usuario
Create Trigger InsertUsuario
On Usuario
After Insert
As
Begin
    Insert Into Bitacora(idUsuario, Fecha, Seccion, Movimiento)
    Select S.idUsuario, GETDATE(), 'Usuario',
           'Insercion de usuario: ' + I.NombreUsuario
    From SesionActiva S, inserted I
End
Go

-- Trigger Update Usuario
Create Trigger UpdateUsuario
On Usuario
After Update
As
Begin
    Insert Into Bitacora(idUsuario, Fecha, Seccion, Movimiento)
    Select S.idUsuario, GETDATE(), 'Usuario',
           'Modificacion de usuario: ' + I.NombreUsuario
    From SesionActiva S, inserted I
End
Go

-- Trigger Delete Usuario
Create Trigger DeleteUsuario
On Usuario
After Delete
As
Begin
    Insert Into Bitacora(idUsuario, Fecha, Seccion, Movimiento)
    Select S.idUsuario, GETDATE(), 'Usuario',
           'Eliminacion de usuario: ' + D.NombreUsuario
    From SesionActiva S, deleted D
End
Go

-- Registra automáticamente en bitácora las operaciones sobre la tabla Viatico

-- Trigger Insert Viatico
Create Trigger InsertViatico
On Viatico
After Insert
As
Begin
    Insert Into Bitacora(idUsuario, Fecha, Seccion, Movimiento)
    Select S.idUsuario, GETDATE(), 'Viatico',
           'Insercion de viatico: ' + I.Nombre
    From SesionActiva S, inserted I
End
Go

-- Trigger Update Viatico
Create Trigger UpdateViatico
On Viatico
After Update
As
Begin
    Insert Into Bitacora(idUsuario, Fecha, Seccion, Movimiento)
    Select S.idUsuario, GETDATE(), 'Viatico',
           'Modificacion de viatico: ' + I.Nombre
    From SesionActiva S, inserted I
End
Go

-- Trigger Delete Viatico
Create Trigger DeleteViatico
On Viatico
After Delete
As
Begin
    Insert Into Bitacora(idUsuario, Fecha, Seccion, Movimiento)
    Select S.idUsuario, GETDATE(), 'Viatico',
           'Eliminacion de viatico: ' + D.Nombre
    From SesionActiva S, deleted D
End
Go

-- Registra automáticamente en bitácora las operaciones sobre la tabla Liquidacion

-- Trigger Insert Liquidacion
Create Trigger InsertLiquidacion
On Liquidacion
After Insert
As
Begin
    Insert Into Bitacora(idUsuario, Fecha, Seccion, Movimiento)
    Select S.idUsuario, GETDATE(), 'Liquidacion',
           'Insercion de liquidacion #' + Cast(I.idLiquidacion As Varchar)
    From SesionActiva S, inserted I
End
Go

-- Trigger Delete Liquidacion
Create Trigger DeleteLiquidacion
On Liquidacion
After Delete
As
Begin
    Insert Into Bitacora(idUsuario, Fecha, Seccion, Movimiento)
    Select S.idUsuario, GETDATE(), 'Liquidacion',
           'Eliminacion de liquidacion #' + Cast(D.idLiquidacion As Varchar)
    From SesionActiva S, deleted D
End
Go

-- Trigger Update Liquidacion
Create Trigger UpdateLiquidacion
On Liquidacion
After Update
As
Begin
    Insert Into Bitacora(idUsuario, Fecha, Seccion, Movimiento)
    Select S.idUsuario, GETDATE(), 'Liquidacion',
           'Modificacion de liquidacion #' + Cast(I.idLiquidacion As Varchar)
    From SesionActiva S, inserted I
End
Go

--Consultas
Select * From Empleado
Select * From Usuario
Select * From Liquidacion
Select * From Bitacora
Select * from DetalleLiquidacion
