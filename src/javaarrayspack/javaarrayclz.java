package javaarrayspack;

import java.util.ArrayList;
import java.util.Collections;

public class javaarrayclz {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> cars= new ArrayList<String>();
		cars.add("Volvo");
		cars.add("BMW");
		cars.add("Ford");
		//cars.add(0,"Mazda");
		cars.set(2,"Opel");
		//cars.remove(0);
		//cars.clear();
		//cars.size();
		Collections.sort(cars);
		for(String i : cars) {
		
		System.out.println(i);

	} 
		/*for(int i=0;i<cars.size();i++)
		{
			System.out.println(cars.get(i));
		}*/
	}

}
