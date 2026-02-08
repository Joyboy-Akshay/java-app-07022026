package com.codegnan.javaapp07022026.mathematics.threedshapes;

import com.codegnan.javaapp07022026.mathematics.shapes.ThreeDshapes;

public class Sphere extends ThreeDshapes{
	int radius;
	
	public Sphere(int radius){
		this.radius=radius;
	}
	
	@Override
	public int calculateSurfaceArea(){
		int SurfaceArea = (int) (4*(3.14159265359)*(radius*radius));
		return SurfaceArea;
	}
	
	@Override
	public int calculateVolume(){
		int volume = (int)((4/3)*(3.14159265359)*(radius*radius*radius));
		return volume;
	}
	
}