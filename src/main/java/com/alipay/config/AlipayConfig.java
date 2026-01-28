package com.alipay.config;

import java.io.FileWriter;
import java.io.IOException;

/* *
 *类名：AlipayConfig
 *功能：基础配置类
 *详细：设置帐户有关信息及返回路径
 *修改日期：2017-04-05
 *说明：
 *以下代码只是为了方便商户测试而提供的样例代码，商户可以根据自己网站的需要，按照技术文档编写,并非一定要使用该代码。
 *该代码仅供学习和研究支付宝接口使用，只是提供一个参考。
 */

public class AlipayConfig {
	
//↓↓↓↓↓↓↓↓↓↓请在这里配置您的基本信息↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓

	// 应用ID,您的APPID，收款账号既是您的APPID对应支付宝账号
	public static String app_id = "9021000135695420";
	
	// 商户私钥，您的PKCS8格式RSA2私钥
    public static String merchant_private_key = "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQDE1rLfCiot1nUI17GWpshy+LSkp3viFb2/KGJtO7J/XnTOGAx3EJ6r/6GiWyCR4qLlsOxyijzS2oGx+tYyDc4Jpgq5cZ22ASa5nY8b8O7VgE65sh23fzOImHMK40qERHJFWneA4QeSZ8aOMb0Q6t7D+KWWKHcEBJohYuvST7k6CQnG2KbowNea5Tlk8n9j9vXG4rcIJ9Ia7xwblAhfWfTLa7j8aMtYSTh1CKmzmwGlbTYc63JvtdiWZfz0ROk1YAwaCMZjYqU3mOURrKy96nhkQY7NWccldST/HIOLCCl2DZS7+nPbU5e3Ar9UjKAO2WBRViMeU9ppjYrUmP8RyDYpAgMBAAECggEAFF0RzDlE+9D/8pY97RP8EMjiB1a8XjtZkfkflaVjZgHjm56pS3gQskKT+jPrPqxvpcuT6pWajUXFvR/yIOOEuULQQTcb1cRwuSsvrvhR/Qx1GIjwwhcKwcrju/CfuOdL2xjs3AxruB28UOGcaa+itCt5FfvBtEy1lVaihvNweixerhlTOVtBi9X1BITv8VU89TNHW6C6MG688UHAuCqdKi/UOS+YMK+Q88ERjLIkBgoDSAZx4L0tSpcNd1tsJhER3ViTIxWSVr7Pr3Bd8mmGQW8ZWunZaMXcKJTrIsZmqUvkVeEAQWb4ZWtx/r75QMSSptGhhkLDRHcFLhI7UUGcAQKBgQDtNn0DJhpTvX5Bseq8mqR9PQiTi+wsZ9hyNnsB/+OhxfNJa2vlHQA3Ms+hQn2BEUqas81x5LOrSSh0BL3ILadfJCq26aiNyqevOqFUya+w0W3D+G0Ip3rSYDseRjECPFtityVhUiIxRYP/8daxIlAhjVbUKpcTqnb66V0jx082CQKBgQDUbZ7MlsHktgBiYsIeE0iRNzp56skYl2oh90Vak5f0SzW9T0uvssLThYHICRDJ0pXyLWTqXz6qEDXUgw2RCj4w3x7Vy0H3i7Wcm6/D/QJrVQD/KfxwddmDdoOdduzZAIJoUt2ZxS6dGjRPifFKAZyZaHYBx1KxoYzo1fXgS1gHIQKBgQDNUU1RLWi6NJkUmb+Ysa1QLUTAGOs54ERrTxaXO3o2qtSSJuWDsN9f553pcViaH3JYhup6+z48Mp1OFlCB9GobIn3KRmI7ID6VoATGE6/7NrpwVhVh2Tyo3Nwurwh6a+2ZevZizymDRi0jmpp+RTngYKrYB2kuf2xubxDMCBZaqQKBgAHVqIdvzeDhyYMQA0krNXc7mN+wrWfu9tWwQwMTPz6235Hw+2BbFN+qyYImweRcUzsyNSrpA6uIVE6vixBznDHj22pRRRKUPE9L8OqqZrjylP2fKTT3b5d5EI3tlwIQxQ+Nl6haUZq9vTHqqRDQjr+sbUh6pjYuhP8FygfT3sDBAoGAJCRkqM/volLxFqp5uRGPbuevbZzYNhx41Vc0B1WIr1BFzrj5eusnStJpgdr66Mjw+5hLTXEzFjFjud1AILo3kd7lJ4oVMBLeYcjYyPGcTnoLmCnUs8spu2xBrU8w5GE5RsYKrwzw1Yg4IitVN9kEucFx7U9w+3wYUoTTJiu2/Ww=";
	
	// 支付宝公钥,查看地址：https://openhome.alipay.com/platform/keyManage.htm 对应APPID下的支付宝公钥。
    public static String alipay_public_key = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAuxJV/zo6SBC/rQpBOulellmjh0Kxe8MHWsN/2ZPINFQnQx9CJky9axr1kcr15uAW4iV30NKi9KQ6RlU79CA+xg1BFuVSN9r0Q3jwtnO8fxC+fvsAbm7R/zYX75/AsRRhZlc9KnSQlBxa1DN4l+0uWTfh/zuMfZ69k+TSrn82QyAVmLRx2Hcqx3/rrVxC0aboUb6Op+YwmDfPLfioK6buPltNI19a3ZGc4rvaLAJjvHGJmKTR15Q7c50QRRetuFkZhep0o2lcsc5X9Mvn5GdEw3iuEuKVnLVdHiXbLtVMoa1VtUxjbGheVCjmNZL7v7FJHJidAKtqcM7bYJ2UBa9mgQIDAQAB";

	// 服务器异步通知页面路径  需http://格式的完整路径，不能加?id=123这类自定义参数，必须外网可以正常访问
	public static String notify_url = "http://srh.nat300.top/notify_url.jsp";

	// 页面跳转同步通知页面路径 需http://格式的完整路径，不能加?id=123这类自定义参数，必须外网可以正常访问
	public static String return_url = "http://srh.nat300.top/newproject/orderxq.html";

	// 签名方式
	public static String sign_type = "RSA2";
	
	// 字符编码格式
	public static String charset = "utf-8";
	
	// 支付宝网关
	public static String gatewayUrl = "https://openapi-sandbox.dl.alipaydev.com/gateway.do";
	
	// 支付宝网关
	public static String log_path = "C:\\";


//↑↑↑↑↑↑↑↑↑↑请在这里配置您的基本信息↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑

    /** 
     * 写日志，方便测试（看网站需求，也可以改成把记录存入数据库）
     * @param sWord 要写入日志里的文本内容
     */
    public static void logResult(String sWord) {
        FileWriter writer = null;
        try {
            writer = new FileWriter(log_path + "alipay_log_" + System.currentTimeMillis()+".txt");
            writer.write(sWord);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}

