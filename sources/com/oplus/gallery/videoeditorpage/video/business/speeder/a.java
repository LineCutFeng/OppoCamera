package com.oplus.gallery.videoeditorpage.video.business.speeder;

import com.oplus.gallery.videoeditorpage.R$string;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;

/* compiled from: CurveSpeedHelper.kt */
/* loaded from: classes11.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f15803a = new a();

    /* compiled from: CurveSpeedHelper.kt */
    /* renamed from: com.oplus.gallery.videoeditorpage.video.business.speeder.a$a  reason: collision with other inner class name */
    /* loaded from: classes11.dex */
    public /* synthetic */ class C1044a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15804a;

        static {
            int[] iArr = new int[SpeederCurveTemplate.values().length];
            try {
                iArr[SpeederCurveTemplate.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SpeederCurveTemplate.MONTAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SpeederCurveTemplate.HEROIC_MOMENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SpeederCurveTemplate.BULLET_TIME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SpeederCurveTemplate.JUMP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SpeederCurveTemplate.FLASH_IN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SpeederCurveTemplate.FLASH_OUT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f15804a = iArr;
        }
    }

    public static int a(int i) {
        Object obj;
        boolean z;
        SpeederCurveTemplate.Companion.getClass();
        Iterator<E> it = SpeederCurveTemplate.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((SpeederCurveTemplate) obj).getValue() == i) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                break;
            }
        }
        SpeederCurveTemplate speederCurveTemplate = (SpeederCurveTemplate) obj;
        if (speederCurveTemplate == null) {
            speederCurveTemplate = SpeederCurveTemplate.NONE;
        }
        switch (C1044a.f15804a[speederCurveTemplate.ordinal()]) {
            case 1:
                return R$string.videoeditor_editor_text_none;
            case 2:
                return R$string.videoeditor_speed_template_montage;
            case 3:
                return R$string.videoeditor_speed_template_hero_moment;
            case 4:
                return R$string.videoeditor_speed_template_bullet_time;
            case 5:
                return R$string.videoeditor_speed_template_jump;
            case 6:
                return R$string.videoeditor_speed_template_flash_in;
            case 7:
                return R$string.videoeditor_speed_template_flash_out;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
