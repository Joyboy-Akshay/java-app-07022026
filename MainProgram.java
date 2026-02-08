package com.codegnan.javaapp07022026.program;

import com.codegnan.javaapp07022026.mathematics.twodshapes.Rectangle;
import com.codegnan.javaapp07022026.mathematics.twodshapes.Square;
import com.codegnan.javaapp07022026.mathematics.threedshapes.Sphere;
import com.codegnan.javaapp07022026.mathematics.threedshapes.Cube;
import java.util.Scanner;

class MainProgram{
	public static void main(String[] args){
		
		Rectangle rectangle = new Rectangle(2,3);
		Square square = new Square(4);
		Cube cube = new Cube(4);
		Sphere sphere = new Sphere(6);
		
		int areaSquare = square.calculateArea();
		int perimeterSquare = square.calculatePerimeter();
		
		System.out.println(areaSquare);
		System.out.println(perimeterSquare);
		
		int areaRectangle=rectangle.calculateArea();
		int perimeterRectangle = rectangle.calculatePerimeter();
		
		System.out.println(areaRectangle);
		System.out.println(perimeterRectangle);
		
		int surfaceAreaOfSphere=sphere.calculateSurfaceArea();
		int volumeOfSphere = sphere.calculateVolume();
		
		System.out.println(surfaceAreaOfSphere);
		System.out.println(volumeOfSphere);
		
		int surfaceAreaOfCube=cube.calculateSurfaceArea();
		int volumeOfCube = cube.calculateVolume();
		
		System.out.println(surfaceAreaOfCube);
		System.out.println(volumeOfCube);
		
		
	}
	
}
		