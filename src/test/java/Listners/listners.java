//package Listners;
//
//import org.testng.ITestContext;
//import org.testng.ITestListener;
//import org.testng.ITestResult;
//
//public class listners  implements ITestListener {
//
//    @Override
//    public void onTestStart(ITestResult result) {
//        System.out.println("------------------ Test Started : " + result.getName() + "------------------");
//        ITestListener.super.onTestStart(result);
//    }
//
//    @Override
//    public void onTestFailure(ITestResult result) {
//        System.out.println("------------------ Test Failed : " + result.getName() + "------------------");
//        ITestListener.super.onTestFailure(result);
//    }
//
//    @Override
//    public void onTestSuccess(ITestResult result) {
//        System.out.println("------------------ Test Success : " + result.getName() + "------------------");
//        ITestListener.super.onTestSuccess(result);
//    }
//
//    @Override
//    public void onStart(ITestContext context) {
//        System.out.println("------------------ Test Started : " + context.getName() + "------------------");
//        ITestListener.super.onStart(context);
//    }
//
//    @Override
//    public void onFinish(ITestContext context) {
//        ITestListener.super.onFinish(context);
//        System.out.println("------------------ Test Finish : " + context.getName() + "------------------");
//    }
//}
