package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.k97;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.pictureeditorpage.app.enhance.common.EnhanceMenuDataAdapter;
import com.oplus.gallery.pictureeditorpage.common.adapter.BaseEditRecycleAdapter;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: EditorEnhanceTextEffectUIController.java */
/* loaded from: classes10.dex */
public final class jh6 extends pe6 {
    public int A = -1;
    public int B = -1;
    public ArrayList C;
    public EnhanceMenuDataAdapter D;
    public yvl E;
    public k97.c F;
    public final iwh G;

    /* compiled from: EditorEnhanceTextEffectUIController.java */
    /* loaded from: classes10.dex */
    public class a implements BaseEditRecycleAdapter.a<yvl> {
        public a() {
        }

        @Override // com.oplus.gallery.pictureeditorpage.common.adapter.BaseEditRecycleAdapter.a
        public final /* bridge */ /* synthetic */ void a(Object obj) {
            yvl yvl = (yvl) obj;
        }

        @Override // com.oplus.gallery.pictureeditorpage.common.adapter.BaseEditRecycleAdapter.a
        public final void b(int i, Object obj) {
            k97.c cVar;
            yvl yvl = (yvl) obj;
            jh6 jh6 = jh6.this;
            if (i != jh6.B && (cVar = jh6.F) != null) {
                k97.b bVar = (k97.b) cVar;
                k97 k97 = k97.this;
                k97.w = yvl;
                if (k97.v) {
                    k97.b0(new l97(bVar, yvl));
                } else {
                    k97.e.j.e(0);
                }
                jh6.A = jh6.B;
                jh6.B = i;
                EditorLinearListView editorLinearListView = jh6.o;
                if (editorLinearListView != null) {
                    editorLinearListView.setKeepFocusItemPosition(i);
                }
            }
        }
    }

    public jh6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        this.b = CollectionsKt.listOf(Integer.valueOf(R$id.horizontal_list));
        this.G = q8h.T();
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        super.G();
        this.G.f();
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture3d_enhance_text_enhance;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(@NonNull AppUiResponder.b bVar) {
        if (kw6.t(bVar)) {
            return R$layout.picture3d_enhance_text_efffect_toolbar_landscape;
        }
        return R$layout.picture3d_enhance_text_efffect_toolbar;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final boolean X() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        this.o = (EditorLinearListView) this.g.findViewById(R$id.horizontal_list);
        ArrayList arrayList = xvl.f12294a;
        this.C = arrayList;
        EnhanceMenuDataAdapter enhanceMenuDataAdapter = new EnhanceMenuDataAdapter(this.c, arrayList);
        this.D = enhanceMenuDataAdapter;
        enhanceMenuDataAdapter.f15322a = true;
        enhanceMenuDataAdapter.g = new a();
        this.G.j(new Function1() { // from class: com.oplus.aiunit.vision.hh6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                fcb fcb = (fcb) obj;
                jh6 jh6 = jh6.this;
                jh6.C.forEach(
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000b: INVOKE  
                      (wrap: java.util.ArrayList : 0x0004: IGET  (r3v2 java.util.ArrayList A[REMOVE]) = (r2v1 'jh6' com.oplus.aiunit.vision.jh6) com.oplus.aiunit.vision.jh6.C java.util.ArrayList)
                      (wrap: com.oplus.aiunit.vision.ih6 : 0x0008: CONSTRUCTOR  (r0v0 com.oplus.aiunit.vision.ih6 A[REMOVE]) = (r2v1 'jh6' com.oplus.aiunit.vision.jh6) call: com.oplus.aiunit.vision.ih6.<init>(com.oplus.aiunit.vision.jh6):void type: CONSTRUCTOR)
                     type: VIRTUAL call: java.util.ArrayList.forEach(java.util.function.Consumer):void in method: com.oplus.aiunit.vision.hh6.invoke(java.lang.Object):java.lang.Object, file: classes10.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.ih6, state: NOT_LOADED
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
                    com.oplus.aiunit.vision.fcb r3 = (com.oplus.aiunit.vision.fcb) r3
                    com.oplus.aiunit.vision.jh6 r2 = com.oplus.aiunit.vision.jh6.this
                    java.util.ArrayList r3 = r2.C
                    com.oplus.aiunit.vision.ih6 r0 = new com.oplus.aiunit.vision.ih6
                    r0.<init>(r2)
                    r3.forEach(r0)
                    com.oplus.aiunit.vision.t3c r3 = com.oplus.aiunit.vision.t3c.a()
                    com.oplus.aiunit.vision.us4 r0 = new com.oplus.aiunit.vision.us4
                    r1 = 3
                    r0.<init>(r2, r1)
                    r3.post(r0)
                    r2 = 0
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hh6.invoke(java.lang.Object):java.lang.Object");
            }
        });
        int indexOf = this.C.indexOf(this.E);
        if (indexOf == -1) {
            indexOf = 0;
        }
        this.B = indexOf;
        EditorLinearListView editorLinearListView = this.o;
        if (editorLinearListView != null) {
            editorLinearListView.setKeepFocusItemPosition(indexOf);
        }
        this.D.F(indexOf);
        this.o.setAdapter(this.D);
    }
}
