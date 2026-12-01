# proyecto_poo – Sistema de Gestión Inmobiliaria (Constructora de Edificios y Condominios)

Proyecto Java Swing (Ant) para **Apache NetBeans**. Persistencia **solo en memoria** con arreglos de objetos.

## Cómo abrirlo
1. NetBeans → *File > Open Project…* → seleccionar la carpeta `proyecto_poo`.
   (Si NetBeans pregunta por regenerar `build-impl.xml`, aceptar.)
2. *Run Project* (F6). La clase principal es `gui.frmLogin`.
   Sin NetBeans: `./ejecutar.sh` (Linux/Mac) o `ejecutar.bat` (Windows).

## Usuarios de prueba
| Usuario  | Clave  | Rol                 |
|----------|--------|---------------------|
| admin    | 123456 | Administrador       |
| asesor1  | 111111 | Asesor Inmobiliario |
| asesor2  | 222222 | Asesor Inmobiliario |
| ing1     | 333333 | Ingeniero (P01)     |
| ing2     | 444444 | Ingeniero (P02)     |

Clientes de prueba: 40000001 (Contado), 40000002 (Hipotecario), 40000003 (Mivivienda).

## Estructura (igual al código guía)
- `clases`   : entidades (Usuario→Empleado, Proyecto, Unidad→Flat/Duplex/Penthouse, Cliente→Contado/Hipotecario/Mivivienda, Adicional, Paquete, Venta, Cuota, Comprobante, AvanceObra, Observacion…)
- `gestion`  : arreglos de objetos y reglas de negocio (`Gestion*`, `Sistema` agrupa todo)
- `gui`      : ventanas JFrame creadas con el **diseñador visual de NetBeans** (cada `frmXxx.java` tiene su `frmXxx.form`; se pueden abrir en la pestaña *Design*)
- `utilitario`: `EscritorioPersonalizado` (fondo), `Ui`, `Fechas`
- `imagenes` : íconos de menú, fondos y tarjetas referenciales

## Flujo de demostración sugerido
1. **asesor1** → *Registrar venta*: elegir cliente, unidad y cuota inicial → queda **Separada** (15 días).
2. *Pagos*: pagar la cuota 1 (inicial) → **Contrato Firmado**, unidad **Vendida**. Probar Factura (exige RUC y razón social).
3. **admin** → *Sistema > Avanzar fecha* para probar separación vencida (**Desistida**) y **En Morosidad** (3 cuotas vencidas).
4. **ing1** → *Avance de obra* a 100% → *Entrega y postventa* → entregar y registrar observaciones.
5. **admin** → *Reportes* (inventario, productividad, cartera morosa, ingresos por rango de fechas).

## Reglas de negocio configurables (constantes)
- Separación S/ 2,000 (`Venta.MONTO_SEPARACION`), vigencia 15 días.
- IGV 18 % solo sobre el 50 % del precio (`Venta.TASA_IGV_EFECTIVA`).
- Contado: 5 % dcto., inicial mín. 30 %. Hipotecario: inicial mín. 10 %. Mivivienda: inicial mín. 7.5 % y bono S/ 27,400 si unidad ≤ S/ 464,200.
- Mora 0.05 % diario (`Cuota.INTERES_MORATORIO_DIARIO`). Cuota mensual ≤ 30 % del ingreso familiar.
