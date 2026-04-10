package cuentas;

/**
 * Clase que representa una cuenta bancaria.
 * Permite consultar el saldo, ingresar dinero y retirarlo.
 */
public class CCuenta {
	
    private String nombre;
    private String cuenta;
    private double saldo;
    private double tipoInteres;
    
    /**
     * Constructor vacío de la cuenta
     */
    public CCuenta()
   
    {
    }

    /**
     * Constructor con datos iniciales de la cuenta
     * @param nom nombre del titular
     * @param cue número de cuenta
     * @param sal saldo inicial
     * @param tipo tipo de interés
     */
    public CCuenta(String nom, String cue, double sal, double tipo)
        {
        nombre =nom;
        cuenta=cue;
        saldo=sal;
    }

    /**
     * Devuelve el saldo actual de la cuenta
     * @return saldo disponible
     */
    public double estado()
       {
        return saldo;
    }

    /**
     * Permite ingresar dinero en la cuenta
     * @param cantidad cantidad que se va a ingresar
     * @throws Exception si la cantidad es negativa
     */
    public void ingresar(double cantidad) throws Exception
        {
        if (cantidad<0)
            throw new Exception("No se puede ingresar una cantidad negativa");
        saldo = saldo + cantidad;
    }

    /**
     * Permite retirar dinero de la cuenta
     * @param cantidad cantidad que se quiere retirar
     * @throws Exception si la cantidad es incorrecta o no hay saldo suficiente
     */
    public void retirar(double cantidad) throws Exception
       {
        if (cantidad <= 0)
            throw new Exception ("No se puede retirar una cantidad negativa");
        if (estado()< cantidad)
            throw new Exception ("No se hay suficiente saldo");
        saldo = saldo - cantidad;
    }
    
    /**
	 * Obtiene el nombre del titular
	 * @return nombre del titular
	 */
    public String getNombre() {
    	return nombre;
    }

    /**
	 * Modifica el nombre del titular
	 * @param nombre nuevo nombre
	 */
    public void setNombre(String nombre) {
    	
        this.nombre = nombre;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getTipoInterés() {
        return tipoInteres;
    }

    public void setTipoInteres(double tipoInteres) {
        this.tipoInteres = tipoInteres;
    }
 }
