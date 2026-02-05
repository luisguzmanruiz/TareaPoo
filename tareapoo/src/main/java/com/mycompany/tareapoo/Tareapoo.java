package com.mycompany.tareapoo;

import processing.core.PApplet;
import models.*;

public class Tareapoo extends PApplet {

    Figura[] figuras;

    public static void main(String[] args) {
        PApplet.main("com.mycompany.tareapoo.Tareapoo");
    }

    @Override
    public void settings() {
        size(800, 600);
    }

@Override
public void setup() {

    figuras = new Figura[10];

    // 🌊 Casco del barco (parte de abajo)
    figuras[0] = new Cuadrado(250, 350, 120, 139, 69, 19);
    figuras[1] = new Cuadrado(370, 350, 120, 139, 69, 19);
    figuras[2] = new Cuadrado(490, 350, 120, 139, 69, 19);

    // 🏠 Cabina
    figuras[3] = new Cuadrado(440, 230, 120, 200, 200, 200);

    // ⚪ Ventanas
    figuras[4] = new Circulo(470, 300, 30, 0, 150, 255);
    figuras[5] = new Circulo(520, 300, 30, 0, 150, 255);

    // 🧱 Chimenea
    figuras[6] = new Cuadrado(450, 200, 30, 80, 80, 80);

    // ☁️ Humo
    figuras[7] = new Circulo(465, 200, 25, 200, 200, 200);
    figuras[8] = new Circulo(480, 180, 20, 210, 210, 210);
    figuras[9] = new Circulo(495, 165, 15, 220, 220, 220);
}

    @Override
    public void draw() {
        background(135, 206, 235);
        fill(0, 105, 148);
rect(0, 420, width, 200); // mar

        for (Figura f : figuras) {
            f.dibujar(this);
        }
    }
}