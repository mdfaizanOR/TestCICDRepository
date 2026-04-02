package TestComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.util.RetryAnalyzerCount;

public class Retry implements IRetryAnalyzer{
    int count = 0;
    int max=1;
    @Override
    public boolean retry(ITestResult result){
        if (count<max)
        {
            count++;
            return true;
        }
        return false;
    }
}
