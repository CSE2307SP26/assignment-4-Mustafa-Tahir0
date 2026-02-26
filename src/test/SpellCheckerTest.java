package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	private SpellChecker spC;

	@BeforeEach
	public void spellcheckerSetup() {
		spC = new SpellChecker();
	}

	@Test
	void wordCountInit() {
		SpellChecker spC2 = new SpellChecker("cat");
		assertEquals(spC2.countWords(), 1);
	}

	@Test
	void wordCountInc() {
		spC.add("cat");
		spC.add("dog");
		assertEquals(spC.countWords(), 2);
	}

	@Test
	void sameWord() {
		spC.add("cat");
		spC.add("cat");
		assertEquals(spC.countWords(), 1);
	}

	@Test
	void propSpell() {
		assertTrue(spC.add("cat"));
	}

	@Test
	void impropSpell() {
		assertFalse(spC.add("enuf"));
	}

	@Test
	void case() {
		spC.add("cat");
		assertTrue(spC.checkSpell("caT"));
		assertTrue(spC.checkSpell("cAt"));
		assertTrue(spC.checkSpell("Cat"));
		assertTrue(spC.checkSpell("cAT"));
		assertTrue(spC.checkSpell("CAT"));
		assertTrue(spC.checkSpell("CaT"));
	}

	@Test
	void recWrong() {
		spC.add("bank");
		spC.add("cat");
		spC.add("dog");
		assertEquals(spC.suggest("bamk"), "bank");
	}

	@Test
	void recCorrect() {
		spC.add("bank");
		spC.add("cat");
		spC.add("dog");
		assertEquals(spC.suggest("bank"), "bank");
	}

	@Test
	void remWord() {
		SpellChecker spC3 = new SpellChecker("cat", "dog");
		spC3.remove("dog");
		assertEquals(spC3.countWords(), 1);
	}

	@Test
	void remWordNot() {
		SpellChecker spC3 = new SpellChecker("cat", "dog");
		assertFalse(spC3.remove("bank"));
	}

	@Test
	void remAll() {
		spC.add("cat");
		spC.add("dog");
		spC.add("bank");
		spC.removeAll();
		assertEquals(spC.countWords(), 0);
	}

}
