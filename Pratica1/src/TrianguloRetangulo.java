

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 1447250
 */
public class TrianguloRetangulo {
    private double h;
    private double c1;
    private double c2;
    
    public TrianguloRetangulo(double c1, double c2){
        this.c1 = c1;
        this.c2 = c2;
       
    }
    public double calculaHipotenusa(){
        h = Math.sqrt(Math.pow(c1, 2) + Math.pow(c2,2));
        return h;
    }
    public double calculaArea(){
        return (c1 + c2) / 2;
    }
}
