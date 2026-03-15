package com.inheritance;

public class C extends A{
	private int z;

	public C(int x, int y,int z) {
		super(x, y);
		this.z = z;
	}

	public int getZ() {
		return z;
	}

	public void setZ(int y) {
		this.z = z;
	}

	@Override
	public String toString() {
		return "C [z=" + z + "]";
	}

	public void add() {
		System.out.println(super.x + super.y + z);
	}

}
