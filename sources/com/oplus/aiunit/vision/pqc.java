package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.meicam.sdk.NvsTimeline;
import com.meicam.themehelper.NvsMusicSelected;
import com.meicam.themehelper.NvsThemeHelper;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.memories.resource.manager.a;
import com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem;

/* compiled from: MeicamThemeHelper.java */
/* loaded from: classes11.dex */
public final class pqc {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8613a;
    public NvsTimeline b;
    public final NvsThemeHelper c = new NvsThemeHelper();
    public final frc d;
    public final ku8 e;
    public String f;
    public String g;
    public String h;
    public MediaInfo i;

    public pqc(Context context, frc frc, ku8 ku8) {
        this.f8613a = context;
        this.d = frc;
        this.e = ku8;
    }

    public static RectF d(float f, float f2, RectF rectF) {
        RectF rectF2 = new RectF();
        rectF2.left = ((rectF.left / f) * 2.0f) - 1.0f;
        rectF2.top = 1.0f - ((rectF.top / f2) * 2.0f);
        rectF2.right = ((rectF.right / f) * 2.0f) - 1.0f;
        rectF2.bottom = 1.0f - ((rectF.bottom / f2) * 2.0f);
        return rectF2;
    }

    public static int e(String str) {
        MusicItem musicItem = null;
        if (TextUtils.isEmpty(str)) {
            kg8.K("MeicamThemeHelper", "getMusicType musicId is null.", null);
            return 0;
        }
        led led = (led) a.t().c;
        led.getClass();
        try {
            musicItem = ((aed) ((aqk) led.f7713a)).m(str);
        } catch (Exception e) {
            mq1.b("queryIconExistedMusic e:", e, "MusicTableHelper", null);
        }
        if (musicItem != null) {
            return 2;
        }
        if (str.startsWith("local#")) {
            return 1;
        }
        return -1;
    }

    public static String f(String str, long[] jArr) {
        kg8.e("MeicamThemeHelper", "parseLocalMusic musicId = " + str, null);
        if (str.startsWith("local#")) {
            try {
                String[] split = str.split("#");
                if (split.length > 3) {
                    long parseInt = (long) Integer.parseInt(split[1]);
                    long parseInt2 = (long) Integer.parseInt(split[2]);
                    String str2 = split[3];
                    kg8.e("MeicamThemeHelper", "parseLocalMusic trimStart = " + parseInt + ", trimEnd = " + parseInt2, null);
                    jArr[0] = parseInt;
                    jArr[1] = parseInt2;
                    if (!TextUtils.isEmpty(str2) && new tt7(str2).e()) {
                        return str2;
                    }
                    kg8.K("MeicamThemeHelper", "parseLocalMusic filePath is not exists", null);
                    return null;
                }
            } catch (Exception e) {
                kg8.K("MeicamThemeHelper", "parseLocalMusic parse local music failed, musicId = " + str + ", e:", e);
            }
        } else {
            kg8.K("MeicamThemeHelper", "parseLocalMusic local music not match, musicId = ".concat(str), null);
        }
        return null;
    }

    public final boolean a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            kg8.I("MeicamThemeHelper", "addThemeCaption failed. title or hint is null or empty. title = " + str + ", hint = " + str2);
            return false;
        }
        NvsThemeHelper nvsThemeHelper = this.c;
        boolean changeCaptionText = nvsThemeHelper.changeCaptionText(str, 0);
        g();
        if (!changeCaptionText) {
            kg8.I("MeicamThemeHelper", "addThemeCaption add title failed. result = " + changeCaptionText + ", title = " + str);
        } else {
            this.f = str;
        }
        boolean changeCaptionText2 = nvsThemeHelper.changeCaptionText(str2, 1);
        int e = this.d.e();
        float dimension = (this.f8613a.getResources().getDimension(R$dimen.memories_editor_theme_hint_text_size) * ((float) e)) / 720.0f;
        boolean changeCaptionFontSize = nvsThemeHelper.changeCaptionFontSize(dimension, 1);
        StringBuilder sb = new StringBuilder("setCaptionHintSize,  videoW = ");
        sb.append(e);
        sb.append(", textSize = ");
        sb.append(dimension);
        sb.append(", result = ");
        mz4.c(sb, changeCaptionFontSize, "MeicamThemeHelper");
        if (!changeCaptionText2) {
            kg8.I("MeicamThemeHelper", "addThemeCaption add hint failed. hintResult = " + changeCaptionText2 + ", hint = " + str2);
        } else {
            this.g = str2;
        }
        kg8.d("MeicamThemeHelper", "addThemeCaption ok, title = " + str + ", hint = " + str2);
        if (changeCaptionText || changeCaptionText2) {
            return true;
        }
        return false;
    }

    public final void b(String str) {
        String str2;
        Exception e;
        String str3;
        String str4;
        Uri uri;
        if (TextUtils.isEmpty(str)) {
            kg8.K("MeicamThemeHelper", "addThemeMusic musicId is null.", null);
            return;
        }
        int e2 = e(str);
        kg8.e("MeicamThemeHelper", dl2.a("addThemeMusic type = ", e2, ", musicId = ", str), null);
        boolean z = false;
        try {
            if (e2 == 1) {
                long[] jArr = new long[2];
                String f = f(str, jArr);
                if (!TextUtils.isEmpty(f)) {
                    Context context = this.f8613a;
                    if (TextUtils.isEmpty(null)) {
                        str4 = wnc.g(context, 2, f);
                    } else {
                        str4 = null;
                    }
                    if (f == null) {
                        uri = null;
                    } else {
                        uri = MediaStore.Audio.Media.getContentUri(com.oplus.gallery.standard_lib.file.utils.a.w(f));
                    }
                    z = this.c.changeMusic(Uri.withAppendedPath(uri, str4).toString(), e2, jArr[0], jArr[1]);
                }
                str2 = null;
            } else {
                str2 = c();
                try {
                    if (!TextUtils.equals(str2, str)) {
                        str3 = str2;
                        try {
                            z = this.c.changeMusic(str, 2, -1, -1);
                            str2 = str3;
                        } catch (Exception e3) {
                            e = e3;
                            str2 = str3;
                            kg8.o("MeicamThemeHelper", "addThemeMusic Exception : ", e);
                            StringBuilder b = s13.b("addThemeMusic type = ", e2, ", musicId = ", str, ", curMusic = ");
                            b.append(str2);
                            b.append(", result = ");
                            b.append(z);
                            kg8.e("MeicamThemeHelper", b.toString(), null);
                            this.h = str;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    str3 = str2;
                }
            }
        } catch (Exception e5) {
            e = e5;
            str2 = null;
        }
        StringBuilder b = s13.b("addThemeMusic type = ", e2, ", musicId = ", str, ", curMusic = ");
        b.append(str2);
        b.append(", result = ");
        b.append(z);
        kg8.e("MeicamThemeHelper", b.toString(), null);
        this.h = str;
    }

    public final String c() {
        kg8.d("MeicamThemeHelper", "getCurrentThemeMusic mCurMusicId = " + this.h);
        if (TextUtils.equals(this.h, "none")) {
            return this.h;
        }
        NvsMusicSelected currentMusicSelected = this.c.getCurrentMusicSelected();
        if (currentMusicSelected == null || currentMusicSelected.selectedType == 1) {
            return this.h;
        }
        kg8.d("MeicamThemeHelper", "getCurrentThemeMusic type = " + currentMusicSelected.selectedType + ", musicId = " + currentMusicSelected.selectedDesc);
        return currentMusicSelected.selectedDesc;
    }

    public final void g() {
        int e = this.d.e();
        float dimension = (this.f8613a.getResources().getDimension(R$dimen.memories_editor_theme_title_text_size) * ((float) e)) / 720.0f;
        NvsThemeHelper nvsThemeHelper = this.c;
        boolean changeCaptionFontSize = nvsThemeHelper.changeCaptionFontSize(dimension, 0);
        boolean changeLetterSpacing = nvsThemeHelper.changeLetterSpacing(105.0f, 0);
        boolean changeCaptionFontWeight = nvsThemeHelper.changeCaptionFontWeight(400, 0);
        StringBuilder sb = new StringBuilder("setCaptionTitleSize, videoW = ");
        sb.append(e);
        sb.append(", textSize = ");
        sb.append(dimension);
        sb.append(", fontResult = ");
        cm0.b(sb, changeCaptionFontSize, ", letterResult = ", changeLetterSpacing, ", fontWeightResult = ");
        mz4.c(sb, changeCaptionFontWeight, "MeicamThemeHelper");
    }
}
