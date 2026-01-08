package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.cast.PlayState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationCast.kt */
/* loaded from: classes9.dex */
public final class nnh extends Lambda implements Function1<PlayState, Unit> {
    final /* synthetic */ lnh this$0;

    /* compiled from: PresentationCast.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7676a;

        static {
            int[] iArr = new int[PlayState.values().length];
            try {
                iArr[PlayState.PREPARED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayState.COMPLETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayState.PLAYING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlayState.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f7676a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nnh(lnh lnh) {
        super(1);
        this.this$0 = lnh;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PlayState playState) {
        invoke(playState);
        return Unit.INSTANCE;
    }

    public final void invoke(PlayState playState) {
        if (playState != null) {
            lnh lnh = this.this$0;
            int i = a.f7676a[playState.ordinal()];
            if (i == 1) {
                w5a w5a = lnh.j;
                if (w5a != null) {
                    w5a.e();
                }
            } else if (i == 2) {
                w5a w5a2 = lnh.j;
                if (w5a2 != null) {
                    w5a2.f();
                }
            } else if (i == 3) {
                w5a w5a3 = lnh.j;
                if (w5a3 != null) {
                    w5a3.d();
                }
            } else if (i != 4) {
                kg8.e("PresentationCast", "initCustomContent, ignore playState: " + playState, null);
            } else {
                w5a w5a4 = lnh.j;
                if (w5a4 != null) {
                    w5a4.g();
                }
            }
        }
    }
}
