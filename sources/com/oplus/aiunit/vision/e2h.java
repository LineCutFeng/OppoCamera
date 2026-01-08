package com.oplus.aiunit.vision;

import com.coui.appcompat.toolbar.COUIToolbar;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoTopMenuDecoration.kt */
/* loaded from: classes9.dex */
public final class e2h extends Lambda implements Function0<Unit> {
    final /* synthetic */ xeg $menuTitle;
    final /* synthetic */ m1h this$0;

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ xeg $menuTitle;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(xeg xeg) {
            super(0);
            this.$menuTitle = xeg;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[updateTitle] update title , is title empty : ");
            String str = this.$menuTitle.c;
            sb.append(str == null || str.length() == 0);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e2h(xeg xeg, m1h m1h) {
        super(0);
        this.$menuTitle = xeg;
        this.this$0 = m1h;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        COUIToolbar cOUIToolbar;
        String str = this.$menuTitle.c;
        COUIToolbar cOUIToolbar2 = this.this$0.j;
        CharSequence charSequence = null;
        if (!Intrinsics.areEqual(str, cOUIToolbar2 != null ? cOUIToolbar2.getTitle() : null)) {
            kg8.z("PhotoTopMenuDecoration", null, new a(this.$menuTitle));
            COUIToolbar cOUIToolbar3 = this.this$0.j;
            if (cOUIToolbar3 != null) {
                cOUIToolbar3.setTitle(this.$menuTitle.c);
            }
        }
        String str2 = this.$menuTitle.d;
        COUIToolbar cOUIToolbar4 = this.this$0.j;
        if (cOUIToolbar4 != null) {
            charSequence = cOUIToolbar4.getSubtitle();
        }
        if (!Intrinsics.areEqual(str2, charSequence) && (cOUIToolbar = this.this$0.j) != null) {
            cOUIToolbar.setSubtitle(this.$menuTitle.d);
        }
        this.this$0.r(this.$menuTitle);
    }
}
