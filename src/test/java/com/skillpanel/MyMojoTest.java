package com.skillpanel;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.io.File;
import org.apache.maven.plugin.testing.MojoRule;
import org.junit.Rule;
import org.junit.Test;

public class MyMojoTest {

  @Rule
  public MojoRule rule = new MojoRule();

  @Test
  public void testTouch() throws Exception {
    File pom = new File("target/test-classes/project-to-test/");
    assertNotNull(pom);
    assertTrue(pom.exists());

    MyMojo myMojo = (MyMojo) rule.lookupConfiguredMojo(pom, "touch");
    assertNotNull(myMojo);
    myMojo.execute();

    File outputDirectory = (File) rule.getVariableValueFromObject(myMojo, "outputDirectory");
    assertNotNull(outputDirectory);
    assertTrue(outputDirectory.exists());
    assertTrue(new File(outputDirectory, "touch.txt").exists());
  }
}
