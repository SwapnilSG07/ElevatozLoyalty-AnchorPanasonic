package com.assetz.tests.retailer;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.assetz.base.BaseTest;
import com.assetz.pages.retailer.QuizPage;

public class QuizTest extends BaseTest {

	@Test
	public void CheckQuizFlow() {

		loginAs("Retailer");

		QuizPage quiz = new QuizPage(driver, wait);

		quiz.clickOnMenu();
		quiz.ClickOnQuizModule();
		quiz.ClickOnParticipateBtn();

		quiz.getQuestionText();
		String ActualQuestion = quiz.getQuestionText();

		Assert.assertEquals(ActualQuestion, "What Does Luxury Mean to You?", "Popup message mismatch");

	}

}
