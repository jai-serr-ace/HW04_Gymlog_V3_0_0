package com.example.hw04_gymlog_v300;

import static org.junit.Assert.assertNotNull;
import android.content.Context;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.annotation.Config;

@RunWith(AndroidJUnit4.class)
@Config(sdk = {34})
public class SimpleRobolectricTest {
    @Test
    public void testContext() {
        Context context = ApplicationProvider.getApplicationContext();
        assertNotNull(context);
    }
}
