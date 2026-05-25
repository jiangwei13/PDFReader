# Add project specific ProGuard rules here.

###### 方法名等混淆指定配置（占位，:app:proguard 打包时会被 ProguardBuilder 重写为完整版本）
-obfuscationdictionary proguard-chinese.txt
##### 类名混淆指定配置
-classobfuscationdictionary proguard-chinese.txt
##### 包名混淆指定配置
-packageobfuscationdictionary proguard-chinese.txt

##### 保护 stringfog 加解密实现类不被 R8 重命名/删除
# oversea_base_module 启用 stringfog 后，字节码会引用 com.stringfog.impl.CustomStringFogImpl
-keep class com.stringfog.impl.** {*;}

##### 保护能力 aar  的 JNI 入口类，禁止混淆
# com.huawei.recharge.featurexzy21.df 含 native 方法(vir/page/qeiprudfaz/fipqrizzz) + System.loadLibrary("3930f271")，
# native 层按 Java_com_huawei_recharge_featurexzy21_df_xxx 符号绑定，类名/方法名一旦被混淆即 UnsatisfiedLinkError
-keep class com.huawei.recharge.featurexzy21.** { *; }
# 通用兜底：保留所有 native 方法名（proguard-android-optimize 默认已含，显式声明更稳）
-keepclasseswithmembernames class * {
    native <methods>;
}
