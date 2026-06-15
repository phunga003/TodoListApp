package data;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MyDataTest {

	@Test
	void test() {
		MyData data = new MyData();
		assertEquals("FizzBuzz", data.name);
		assertEquals("FooBar", data.desc);
		
	}

}
