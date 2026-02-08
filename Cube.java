package com.codegnan.javaapp07022026.mathematics.threedshapes;

import com.codegnan.javaapp07022026.mathematics.shapes.ThreeDshapes;

public class Cube extends ThreeDshapes{
	int area;
	public Cube(int area){
		this.area=area;
	}
	
	@Override
	public int calculateSurfaceArea(){
		int SurfaceArea = 6*(area*area);
		return SurfaceArea;
	}
	
	@Override
	public int calculateVolume(){
		int volume = area*area*area;
		return volume;
	}
	
}
		