# Safe R8 shrinking rules: strip unused third-party library bloat without breaking
# decompiled first-party classes, ObjectBox, Gson, EventBus, ViewBinding, or custom Views.
-dontobfuscate
-dontwarn **
-keepattributes *Annotation*,Signature,InnerClasses,EnclosingMethod,Exceptions,SourceFile,LineNumberTable

# Keep all first-party app classes and restored accessibility service
-keep class com.cxincx.** { *; }
-keep class com.google.android.accessibility.** { *; }

# Keep all short-package first-party/helper classes (avoid stripping any decompiled helpers)
-keep class a0.** { *; }
-keep class a2.** { *; }
-keep class a4.** { *; }
-keep class a6.** { *; }
-keep class a8.** { *; }
-keep class b0.** { *; }
-keep class b4.** { *; }
-keep class c0.** { *; }
-keep class c3.** { *; }
-keep class c4.** { *; }
-keep class c5.** { *; }
-keep class d0.** { *; }
-keep class d3.** { *; }
-keep class d4.** { *; }
-keep class da.** { *; }
-keep class e0.** { *; }
-keep class e4.** { *; }
-keep class f1.** { *; }
-keep class f6.** { *; }
-keep class f8.** { *; }
-keep class g1.** { *; }
-keep class g4.** { *; }
-keep class h1.** { *; }
-keep class h4.** { *; }
-keep class h9.** { *; }
-keep class i4.** { *; }
-keep class j7.** { *; }
-keep class j8.** { *; }
-keep class k0.** { *; }
-keep class k8.** { *; }
-keep class l3.** { *; }
-keep class l5.** { *; }
-keep class n2.** { *; }
-keep class o0.** { *; }
-keep class o1.** { *; }
-keep class o3.** { *; }
-keep class o9.** { *; }
-keep class q2.** { *; }
-keep class r7.** { *; }
-keep class s4.** { *; }
-keep class s5.** { *; }
-keep class t0.** { *; }
-keep class t2.** { *; }
-keep class t4.** { *; }
-keep class u2.** { *; }
-keep class v2.** { *; }
-keep class v5.** { *; }
-keep class w0.** { *; }
-keep class x3.** { *; }
-keep class x5.** { *; }
-keep class x9.** { *; }
-keep class y2.** { *; }
-keep class z3.** { *; }
-keep class z5.** { *; }

# Keep reflection-heavy libraries and custom UI widgets used in XML layouts
-keep class io.objectbox.** { *; }
-keep class com.alicloud.databox.** { *; }
-keep class com.thegrizzlylabs.** { *; }
-keep class org.simpleframework.xml.** { *; }
-keep class com.loper7.** { *; }
-keep class com.haibin.** { *; }
-keep class com.andrognito.** { *; }
-keep class com.flask.** { *; }
-keep class com.yanzhenjie.** { *; }
-keep class com.github.mikephil.** { *; }
-keep class com.google.android.flexbox.** { *; }
-keep class com.hjq.** { *; }
-keep class com.rd.** { *; }
-keep class com.scwang.** { *; }
-keep class com.yalantis.ucrop.** { *; }
-keep class org.greenrobot.eventbus.** { *; }
-keep class com.google.gson.** { *; }

# Keep all Android Views / Fragments referenced from XML
-keep public class * extends android.view.View {
    public <init>(android.content.Context);
    public <init>(android.content.Context, android.util.AttributeSet);
    public <init>(android.content.Context, android.util.AttributeSet, int);
    public void set*(...);
}
-keep public class * extends androidx.fragment.app.Fragment {
    public <init>();
}
