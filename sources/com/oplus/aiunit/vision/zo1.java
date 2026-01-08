package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import com.oplus.aiunit.vision.y11;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.pictureeditorpage.PhotoEditorActivity;
import java.util.Set;
import java.util.concurrent.Future;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseEditViewAction.kt */
/* loaded from: classes10.dex */
public abstract class zo1<T> extends fln {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zo1(PhotoEditorActivity photoEditorActivity, l6b l6b) {
        super(photoEditorActivity, l6b);
        Intrinsics.checkNotNullParameter(photoEditorActivity, "activity");
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
    }

    public final void i(Intent intent) {
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        boolean z2 = false;
        boolean b = p7b.b("editor_from_photo", false, intent);
        boolean areEqual = Intrinsics.areEqual("android.intent.action.EDIT", intent.getAction());
        if (b) {
            k(j(intent));
        } else {
            BaseActivity baseActivity = this.f4198a;
            if (!areEqual && !ArraysKt.contains((String[]) ArraysKt.plus((Object[]) ((String[]) y11.a.D.getValue()), (Object[]) ((String[]) y11.a.E.getValue())), intent.getAction())) {
                Set<String> categories = intent.getCategories();
                if (categories == null || !categories.contains("android.intent.category.MONKEY")) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    String g = OplusEnvironment.g();
                    if (g == null || g.length() == 0) {
                        z2 = true;
                    }
                    if (!z2) {
                        tt7 tt7 = new tt7(vdo.a(wdo.a(g), tt7.c, "Pictures/01.jpg"));
                        if (tt7.e()) {
                            intent.putExtra("editor_image_uri", Uri.fromFile(tt7.b).toString());
                            k(j(intent));
                        }
                    }
                } else {
                    kg8.K("BaseEditViewAction", "[dealFromDebug] unexpected launch!", null);
                    int i = R$string.picture3d_exit_photoeditor_with_empty_photo_list;
                    Toast toast = kim.f6341a;
                    if (toast != null) {
                        toast.cancel();
                        kim.f6341a = null;
                    }
                    kim.c(i);
                    baseActivity.finish();
                }
            } else if (intent.getData() == null) {
                k(j(intent));
            } else {
                baseActivity.S().i(new ecb(intent) { // from class: com.oplus.aiunit.vision.wo1
                    public final /* synthetic */ Intent b;

                    {
                        this.b = r2;
                    }

                    @Override // com.oplus.aiunit.vision.ecb
                    public final Object e(fcb fcb) {
                        zo1 zo1 = zo1.this;
                        Intrinsics.checkNotNullParameter(zo1, "this$0");
                        Intent intent2 = this.b;
                        Intrinsics.checkNotNullParameter(intent2, "$intent");
                        Intrinsics.checkNotNullParameter(fcb, "it");
                        return Boolean.valueOf(qf0.e(t0d.c(zo1.f4198a, intent2.getData())));
                    }
                }, new wd8(intent) { // from class: com.oplus.aiunit.vision.xo1
                    public final /* synthetic */ Intent b;

                    {
                        this.b = r2;
                    }

                    @Override // com.oplus.aiunit.vision.wd8
                    public final void a(Future future) {
                        zo1 zo1 = zo1.this;
                        Intrinsics.checkNotNullParameter(zo1, "this$0");
                        Intent intent2 = this.b;
                        Intrinsics.checkNotNullParameter(intent2, "$intent");
                        Intrinsics.checkNotNullParameter(future, "future");
                        zo1.f4198a.runOnUiThread(
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x001a: INVOKE  
                              (wrap: com.oplus.gallery.basebiz.uikit.activity.BaseActivity : 0x0013: IGET  (r0v3 com.oplus.gallery.basebiz.uikit.activity.BaseActivity A[REMOVE]) = (r1v0 'zo1' com.oplus.aiunit.vision.zo1) com.oplus.aiunit.vision.fln.a com.oplus.gallery.basebiz.uikit.activity.BaseActivity)
                              (wrap: com.oplus.aiunit.vision.yo1 : 0x0017: CONSTRUCTOR  (r2v0 com.oplus.aiunit.vision.yo1 A[REMOVE]) = 
                              (r1v0 'zo1' com.oplus.aiunit.vision.zo1)
                              (r3v1 'intent2' android.content.Intent)
                              (r4v0 'future' java.util.concurrent.Future)
                             call: com.oplus.aiunit.vision.yo1.<init>(com.oplus.aiunit.vision.zo1, android.content.Intent, java.util.concurrent.Future):void type: CONSTRUCTOR)
                             type: VIRTUAL call: android.app.Activity.runOnUiThread(java.lang.Runnable):void in method: com.oplus.aiunit.vision.xo1.a(java.util.concurrent.Future):void, file: classes10.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                            	at java.base/java.util.ArrayList.forEach(Unknown Source)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.yo1, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                            	... 15 more
                            */
                        /*
                            this = this;
                            java.lang.String r0 = "this$0"
                            com.oplus.aiunit.vision.zo1 r1 = com.oplus.aiunit.vision.zo1.this
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            java.lang.String r0 = "$intent"
                            android.content.Intent r3 = r3.b
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                            java.lang.String r0 = "future"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                            com.oplus.gallery.basebiz.uikit.activity.BaseActivity r0 = r1.f4198a
                            com.oplus.aiunit.vision.yo1 r2 = new com.oplus.aiunit.vision.yo1
                            r2.<init>(r1, r3, r4)
                            r0.runOnUiThread(r2)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xo1.a(java.util.concurrent.Future):void");
                    }
                });
            }
        }
        if (b) {
            str = "com.coloros.gallery3d";
        } else {
            str = "null";
        }
        Intrinsics.checkNotNullParameter(str, "value");
        gm4.f4647a = str;
    }

    public abstract Bundle j(Intent intent);

    public abstract void k(T t);
}
