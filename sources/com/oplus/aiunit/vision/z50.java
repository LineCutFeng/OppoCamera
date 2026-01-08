package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.AiIDPhotoSizeMenuDataAdapter;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.b;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.c;
import com.oplus.tblplayer.monitor.ErrorCode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiIDPhotoSizeSheet.kt */
/* loaded from: classes10.dex */
public final class z50 implements o2a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f12844a;
    public final /* synthetic */ rug b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d = true;

    public z50(b bVar, rug rug, boolean z) {
        this.f12844a = bVar;
        this.b = rug;
        this.c = z;
    }

    @Override // com.oplus.aiunit.vision.o2a
    public final void a(int i) {
        bm9.a("onFailed: code = ", i, "AiIDPhotoSizeSheet", null);
        b bVar = this.f12844a;
        bVar.f0().post(new Runnable(i, this.b, this.d) { // from class: com.oplus.aiunit.vision.y50
            public final /* synthetic */ int b;
            public final /* synthetic */ rug c;
            public final /* synthetic */ boolean d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                b bVar2 = b.this;
                Intrinsics.checkNotNullParameter(bVar2, "this$0");
                rug rug = this.c;
                Intrinsics.checkNotNullParameter(rug, "$entry");
                if (!bVar2.w) {
                    AiIDPhotoSizeMenuDataAdapter aiIDPhotoSizeMenuDataAdapter = null;
                    int i2 = this.b;
                    boolean z2 = this.d;
                    switch (i2) {
                        case ErrorCode.REASON_TEE:
                        case 12001:
                        case 12002:
                            if (!z2) {
                                if (!rug.f) {
                                    c cVar = bVar2.z;
                                    if (cVar != null) {
                                        int i3 = cVar.E;
                                        cVar.F = i3;
                                        EditorLinearListView editorLinearListView = cVar.o;
                                        if (editorLinearListView != null) {
                                            editorLinearListView.setKeepFocusItemPosition(i3);
                                        }
                                        AiIDPhotoSizeMenuDataAdapter aiIDPhotoSizeMenuDataAdapter2 = cVar.B;
                                        if (aiIDPhotoSizeMenuDataAdapter2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                        } else {
                                            aiIDPhotoSizeMenuDataAdapter = aiIDPhotoSizeMenuDataAdapter2;
                                        }
                                        aiIDPhotoSizeMenuDataAdapter.z(cVar.F);
                                        break;
                                    }
                                } else {
                                    c cVar2 = bVar2.z;
                                    if (cVar2 != null) {
                                        cVar2.A0();
                                        break;
                                    }
                                }
                            } else {
                                c cVar3 = bVar2.z;
                                if (cVar3 != null) {
                                    boolean z3 = rug.f;
                                    er4 er4 = cVar3.H;
                                    if (er4 == null || !er4.f()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (!z && cVar3.O) {
                                        Context context = cVar3.c;
                                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                                        er4.a aVar = new er4.a(context);
                                        aVar.f8573a.setNegativeButton(R$string.picture3d_aiidphoto_dialog_btn_ok, (DialogInterface.OnClickListener) 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0053: INVOKE  
                                              (wrap: com.coui.appcompat.dialog.COUIAlertDialogBuilder : 0x0051: IGET  (r2v8 com.coui.appcompat.dialog.COUIAlertDialogBuilder A[REMOVE]) = (r3v4 'aVar' com.oplus.aiunit.vision.er4$a) com.oplus.aiunit.vision.pn1.a com.coui.appcompat.dialog.COUIAlertDialogBuilder)
                                              (wrap: int : 0x004a: SGET  (r6v2 int A[REMOVE]) =  com.oplus.gallery.photoeditor.R$string.picture3d_aiidphoto_dialog_btn_ok int)
                                              (wrap: android.content.DialogInterface$OnClickListener : ?: CAST (android.content.DialogInterface$OnClickListener) (wrap: com.oplus.aiunit.vision.hc6 : 0x004e: CONSTRUCTOR  (r7v1 com.oplus.aiunit.vision.hc6 A[REMOVE]) = (r2v7 'z3' boolean), (r8v9 'cVar3' com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.c) call: com.oplus.aiunit.vision.hc6.<init>(boolean, com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.c):void type: CONSTRUCTOR))
                                             type: VIRTUAL call: com.coui.appcompat.dialog.COUIAlertDialogBuilder.setNegativeButton(int, android.content.DialogInterface$OnClickListener):com.coui.appcompat.dialog.COUIAlertDialogBuilder in method: com.oplus.aiunit.vision.y50.run():void, file: classes10.dex
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:151)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:281)
                                            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:79)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.hc6, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:320)
                                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                                            	... 47 more
                                            */
                                        /*
                                        // Method dump skipped, instructions count: 224
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.y50.run():void");
                                    }
                                });
                            }

                            @Override // com.oplus.aiunit.vision.o2a
                            public final void b(vy4 vy4, int i) {
                                Intrinsics.checkNotNullParameter(vy4, "cropRect");
                                kg8.e("AiIDPhotoSizeSheet", "onSuccess: status = " + i, null);
                                this.f12844a.f0().post(new Runnable(this.b, vy4, this.c, this.d) { // from class: com.oplus.aiunit.vision.x50
                                    public final /* synthetic */ rug b;
                                    public final /* synthetic */ vy4 c;
                                    public final /* synthetic */ boolean d;
                                    public final /* synthetic */ boolean e;

                                    {
                                        this.b = r2;
                                        this.c = r3;
                                        this.d = r4;
                                        this.e = r5;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        p6f p6f;
                                        p6f p6f2;
                                        b bVar = b.this;
                                        Intrinsics.checkNotNullParameter(bVar, "this$0");
                                        rug rug = this.b;
                                        Intrinsics.checkNotNullParameter(rug, "$entry");
                                        vy4 vy42 = this.c;
                                        Intrinsics.checkNotNullParameter(vy42, "$cropRect");
                                        if (!bVar.w) {
                                            bVar.s = rug;
                                            bVar.v = vy42;
                                            zd6 zd6 = bVar.e;
                                            Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoBaseState");
                                            g50 g50 = ((yb6) zd6).q;
                                            if (g50 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("aiIDPhotoPreviewManager");
                                                g50 = null;
                                            }
                                            PhotoEditorView photoEditorView = bVar.d;
                                            Intrinsics.checkNotNullExpressionValue(photoEditorView, "access$getMPhotoView$p$s-134225393(...)");
                                            boolean z = this.d;
                                            if (z) {
                                                p6f = new p6f(R$color.picture3d_background_color_white);
                                            } else {
                                                y40 c0 = bVar.c0();
                                                if (c0 != null) {
                                                    p6f = c0.e;
                                                } else {
                                                    p6f = null;
                                                }
                                            }
                                            g50.b(photoEditorView, bVar.e0(rug, p6f, vy42), true);
                                            boolean z2 = this.e;
                                            if (z) {
                                                bVar.t = new p6f(R$drawable.picture3d_editor_ic_background_color_white_normal);
                                                int i2 = rug.g;
                                                if (z2) {
                                                    bVar.f0().post(
                                                    /*  JADX ERROR: Method code generation error
                                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0074: INVOKE  
                                                          (wrap: android.os.Handler : 0x006b: INVOKE  (r9v3 android.os.Handler A[REMOVE]) = (r0v0 'bVar' com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.b) type: VIRTUAL call: com.oplus.aiunit.vision.ok.f0():android.os.Handler)
                                                          (wrap: com.oplus.aiunit.vision.w50 : 0x0071: CONSTRUCTOR  (r2v8 com.oplus.aiunit.vision.w50 A[REMOVE]) = (r1v2 'i2' int) call: com.oplus.aiunit.vision.w50.<init>(int):void type: CONSTRUCTOR)
                                                         type: VIRTUAL call: android.os.Handler.post(java.lang.Runnable):boolean in method: com.oplus.aiunit.vision.x50.run():void, file: classes10.dex
                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.w50, state: NOT_LOADED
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
                                                        	... 35 more
                                                        */
                                                    /*
                                                        this = this;
                                                        com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.b r0 = com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.b.this
                                                        java.lang.String r1 = "this$0"
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
                                                        com.oplus.aiunit.vision.rug r1 = r9.b
                                                        java.lang.String r2 = "$entry"
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
                                                        com.oplus.aiunit.vision.vy4 r2 = r9.c
                                                        java.lang.String r3 = "$cropRect"
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
                                                        boolean r3 = r0.w
                                                        if (r3 == 0) goto L_0x001b
                                                        goto L_0x0090
                                                    L_0x001b:
                                                        r0.s = r1
                                                        r0.v = r2
                                                        com.oplus.aiunit.vision.zd6 r3 = r0.e
                                                        java.lang.String r4 = "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoBaseState"
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
                                                        com.oplus.aiunit.vision.yb6 r3 = (com.oplus.aiunit.vision.yb6) r3
                                                        com.oplus.aiunit.vision.g50 r3 = r3.q
                                                        r4 = 0
                                                        if (r3 == 0) goto L_0x002e
                                                        goto L_0x0034
                                                    L_0x002e:
                                                        java.lang.String r3 = "aiIDPhotoPreviewManager"
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                                                        r3 = r4
                                                    L_0x0034:
                                                        com.oplus.gallery.photoeditor.base.PhotoEditorView r5 = r0.d
                                                        java.lang.String r6 = "access$getMPhotoView$p$s-134225393(...)"
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
                                                        boolean r6 = r9.d
                                                        if (r6 == 0) goto L_0x0047
                                                        com.oplus.aiunit.vision.p6f r7 = new com.oplus.aiunit.vision.p6f
                                                        int r8 = com.oplus.gallery.photoeditor.R$color.picture3d_background_color_white
                                                        r7.<init>(r8)
                                                        goto L_0x0051
                                                    L_0x0047:
                                                        com.oplus.aiunit.vision.y40 r7 = r0.c0()
                                                        if (r7 == 0) goto L_0x0050
                                                        com.oplus.aiunit.vision.p6f r7 = r7.e
                                                        goto L_0x0051
                                                    L_0x0050:
                                                        r7 = r4
                                                    L_0x0051:
                                                        com.oplus.aiunit.vision.y40 r2 = r0.e0(r1, r7, r2)
                                                        r7 = 1
                                                        r3.b(r5, r2, r7)
                                                        boolean r9 = r9.e
                                                        if (r6 == 0) goto L_0x0078
                                                        com.oplus.aiunit.vision.p6f r2 = new com.oplus.aiunit.vision.p6f
                                                        int r3 = com.oplus.gallery.photoeditor.R$drawable.picture3d_editor_ic_background_color_white_normal
                                                        r2.<init>(r3)
                                                        r0.t = r2
                                                        int r1 = r1.g
                                                        if (r9 != 0) goto L_0x006b
                                                        goto L_0x0089
                                                    L_0x006b:
                                                        android.os.Handler r9 = r0.f0()
                                                        com.oplus.aiunit.vision.w50 r2 = new com.oplus.aiunit.vision.w50
                                                        r2.<init>(r1)
                                                        r9.post(r2)
                                                        goto L_0x0089
                                                    L_0x0078:
                                                        com.oplus.aiunit.vision.y40 r2 = r0.c0()
                                                        if (r2 == 0) goto L_0x0081
                                                        com.oplus.aiunit.vision.p6f r2 = r2.e
                                                        goto L_0x0082
                                                    L_0x0081:
                                                        r2 = r4
                                                    L_0x0082:
                                                        r0.t = r2
                                                        if (r9 == 0) goto L_0x0089
                                                        com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.b.h0(r1, r4)
                                                    L_0x0089:
                                                        com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.c r9 = r0.z
                                                        if (r9 == 0) goto L_0x0090
                                                        r9.z0(r7)
                                                    L_0x0090:
                                                        return
                                                    */
                                                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x50.run():void");
                                                }
                                            });
                                        }
                                    }
