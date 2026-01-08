package com.meicam.themehelper;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Log;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsAudioTrack;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsTimelineCaption;
import com.meicam.sdk.NvsTimelineVideoFx;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoTrack;
import com.meicam.sdk.NvsVideoTransition;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.fu;
import com.oplus.aiunit.vision.j5i;
import com.oplus.aiunit.vision.q93;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.StoryBoardUtils;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class NvsThemeHelper {
    public static final int NVS_MAX_IMAGE_FILE_COUNT = 41;
    public static final long NVS_MAX_TIME_LINE_LENGTH = 90000000;
    public static final int NVS_MIN_IMAGE_FILE_COUNT = 5;
    private static final String TAG = "NvsThemeHelper";
    private String m_caption1Font;
    private String m_caption1FontFile;
    private String m_caption2Font;
    private String m_caption2FontFile;
    private Context m_context;
    private NvsTimelineVideoFx m_endingFx;
    private ArrayList<NvsImageFileDesc> m_inputIamgeInfo;
    private String m_themeAssetID;
    private NvsTimeline m_timeline;
    private NvsStreamingContext m_streamingContext = null;
    private long timeBase = 1000000;
    private long clipMaxLen = 1000000 * 10;
    private long timeLineMaxLen = NVS_MAX_TIME_LINE_LENGTH;
    private boolean isRebuildCaptionTrans = false;
    private NvsTimelineCaption m_caption1 = null;
    private PointF m_caption1Trans = null;
    private String m_caption1Text = new String();
    private int m_caption1FontWeight = 0;
    private float m_caption1FontSize = -1.0f;
    private float m_caption1LetterSpacing = 100.0f;
    private NvsTimelineCaption m_caption2 = null;
    private PointF m_caption2Trans = null;
    private String m_caption2Text = new String();
    private int m_caption2FontWeight = 0;
    private float m_caption2FontSize = -1.0f;
    private float m_caption2LetterSpacing = 100.0f;
    private int m_selectedMusicType = -1;
    private float m_musicVolumeGain = 1.0f;
    private int m_selectedExtMusicIdx = -1;
    private String m_selectedLocalMusic = null;
    private long m_selectedLocalMusicStart = -1;
    private long m_selectedLocalMusicEnd = -1;
    private long m_maxTotalTime = NVS_MAX_TIME_LINE_LENGTH;
    private RectF coverStartROI = null;
    private RectF coverEndROI = null;
    private Map<String, NvsThemeAsset> mThemeAssetMap = new HashMap();
    private ArrayList<NvsMusicFileDesc> mMusicFileList = new ArrayList<>();

    /* loaded from: classes6.dex */
    public class NvsThemeAsset {
        public boolean isDownload;
        public StringBuilder m_captionStyleId1;
        public StringBuilder m_captionStyleId2;
        public StringBuilder m_endingFxId;
        public ArrayList<NvsMusicPointDesc> m_musicPoints;
        public StringBuilder m_themeId;
        public ArrayList<StringBuilder> m_transIDList;

        private NvsThemeAsset() {
            this.isDownload = false;
            this.m_transIDList = new ArrayList<>();
            this.m_musicPoints = new ArrayList<>();
        }
    }

    private void addCaption(NvsTimeline nvsTimeline, NvsThemeAsset nvsThemeAsset) {
        String str;
        String str2;
        nvsTimeline.removeCaption(this.m_caption1);
        nvsTimeline.removeCaption(this.m_caption2);
        int i = 0;
        if (nvsThemeAsset.m_musicPoints.size() > 0) {
            i = nvsThemeAsset.m_musicPoints.get(0).cutPoint;
        }
        StringBuilder sb = nvsThemeAsset.m_captionStyleId1;
        if (sb != null) {
            str = sb.toString();
        } else {
            str = "";
        }
        StringBuilder sb2 = nvsThemeAsset.m_captionStyleId2;
        if (sb2 != null) {
            str2 = sb2.toString();
        } else {
            str2 = "";
        }
        long j = (long) (i * 1000);
        NvsTimelineCaption addCaption = nvsTimeline.addCaption(this.m_caption1Text, 0, j, str);
        this.m_caption1 = addCaption;
        if (addCaption == null) {
            Log.e(TAG, "failed to add caption1");
            return;
        }
        addCaption.setTextAlignment(1);
        float f = this.m_caption1FontSize;
        if (f > -1.0f) {
            this.m_caption1.setFontSize(f);
        }
        String str3 = this.m_caption1Font;
        if (str3 != null) {
            this.m_caption1.setFontFamily(str3);
        }
        String str4 = this.m_caption1FontFile;
        if (str4 != null) {
            this.m_caption1.setFontByFilePath(str4);
        }
        int i2 = this.m_caption1FontWeight;
        if (i2 > 0) {
            this.m_caption1.setWeight(i2);
        }
        this.m_caption1.setLetterSpacing(this.m_caption1LetterSpacing);
        autoWrapText1();
        NvsTimelineCaption addCaption2 = nvsTimeline.addCaption(this.m_caption2Text, 0, j, str2);
        this.m_caption2 = addCaption2;
        if (addCaption2 == null) {
            Log.e(TAG, "failed to add caption2");
            return;
        }
        addCaption2.setTextAlignment(1);
        float f2 = this.m_caption2FontSize;
        if (f2 > -1.0f) {
            this.m_caption2.setFontSize(f2);
        }
        String str5 = this.m_caption2Font;
        if (str5 != null) {
            this.m_caption2.setFontFamily(str5);
        }
        String str6 = this.m_caption2FontFile;
        if (str6 != null) {
            this.m_caption2.setFontByFilePath(str6);
        }
        int i3 = this.m_caption2FontWeight;
        if (i3 > 0) {
            this.m_caption2.setWeight(i3);
        }
        this.m_caption2.setLetterSpacing(this.m_caption2LetterSpacing);
        if (this.isRebuildCaptionTrans) {
            PointF pointF = this.m_caption1Trans;
            if (pointF != null) {
                this.m_caption1.setCaptionTranslation(pointF);
            }
            PointF pointF2 = this.m_caption2Trans;
            if (pointF2 != null) {
                this.m_caption2.setCaptionTranslation(pointF2);
            }
        }
        autoWrapText2();
    }

    private void addEndingFx(NvsTimeline nvsTimeline, NvsThemeAsset nvsThemeAsset) {
        nvsTimeline.removeTimelineVideoFx(this.m_endingFx);
        long duration = nvsTimeline.getDuration();
        if (duration > NVS_MAX_TIME_LINE_LENGTH) {
            duration = 90000000;
        }
        StringBuilder sb = nvsThemeAsset.m_endingFxId;
        if (sb != null) {
            long j = this.timeBase;
            this.m_endingFx = nvsTimeline.addPackagedTimelineVideoFx((long) (((double) duration) - (((double) j) * 1.5d)), (long) (((double) j) * 1.5d), sb.toString());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x007f A[LOOP:0: B:34:0x007d->B:35:0x007f, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void addMusicFile(com.meicam.sdk.NvsTimeline r23, java.lang.String r24, boolean r25) {
        /*
            r22 = this;
            r0 = r22
            r1 = r24
            if (r1 != 0) goto L_0x0007
            return
        L_0x0007:
            java.lang.String r2 = ""
            if (r1 != r2) goto L_0x000c
            return
        L_0x000c:
            java.lang.String r2 = "assets:/"
            java.lang.String r2 = r2.concat(r1)
            if (r25 == 0) goto L_0x0015
            r2 = r1
        L_0x0015:
            java.lang.String r3 = "oppo helper"
            android.util.Log.d(r3, r1)
            com.meicam.sdk.NvsStreamingContext r1 = r0.m_streamingContext
            com.meicam.sdk.NvsAVFileInfo r1 = r1.getAVFileInfo(r2)
            if (r1 != 0) goto L_0x0023
            return
        L_0x0023:
            int r3 = r1.getAudioStreamCount()
            r4 = 1
            if (r3 >= r4) goto L_0x002b
            return
        L_0x002b:
            long r3 = r23.getDuration()
            r5 = 0
            long r6 = r1.getAudioStreamDuration(r5)
            long r8 = r0.timeBase
            long r6 = r6 / r8
            long r6 = r6 * r8
            r10 = 0
            if (r25 == 0) goto L_0x0068
            long r12 = r0.m_selectedLocalMusicStart
            int r1 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r1 < 0) goto L_0x0068
            long r14 = r0.m_selectedLocalMusicEnd
            int r1 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r1 <= 0) goto L_0x0068
            long r12 = r12 / r8
            long r12 = r12 * r8
            long r14 = r14 / r8
            long r14 = r14 * r8
            long r16 = r14 - r12
            r18 = 2
            long r20 = r8 * r18
            int r1 = (r16 > r20 ? 1 : (r16 == r20 ? 0 : -1))
            if (r1 <= 0) goto L_0x005d
            int r1 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r1 <= 0) goto L_0x005f
            long r16 = r6 - r12
            goto L_0x005f
        L_0x005d:
            r16 = r6
        L_0x005f:
            long r8 = r8 * r18
            int r1 = (r16 > r8 ? 1 : (r16 == r8 ? 0 : -1))
            if (r1 >= 0) goto L_0x0066
            goto L_0x0068
        L_0x0066:
            r10 = r12
            goto L_0x006a
        L_0x0068:
            r16 = r6
        L_0x006a:
            r1 = 0
            r6 = r23
            r6.setThemeMusicVolumeGain(r1, r1)
            com.meicam.sdk.NvsAudioTrack r1 = r23.appendAudioTrack()
            long r3 = r3 + r16
            long r6 = r0.timeBase
            long r3 = r3 - r6
            long r3 = r3 / r16
            int r0 = (int) r3
            r9 = r5
        L_0x007d:
            if (r9 >= r0) goto L_0x008a
            long r7 = r10 + r16
            r3 = r1
            r4 = r2
            r5 = r10
            r3.appendClip(r4, r5, r7)
            int r9 = r9 + 1
            goto L_0x007d
        L_0x008a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.meicam.themehelper.NvsThemeHelper.addMusicFile(com.meicam.sdk.NvsTimeline, java.lang.String, boolean):void");
    }

    private void autoWrapText1() {
        String str;
        double d;
        if (this.m_caption1 != null && (str = this.m_caption1Text) != null && !str.equals("")) {
            this.m_caption1.setText(this.m_caption1Text);
            RectF textBoundingRect = this.m_caption1.getTextBoundingRect();
            int i = this.m_timeline.getVideoRes().imageWidth;
            String str2 = this.m_caption1Text;
            int length = str2.length();
            while (true) {
                d = ((double) i) * 0.92d;
                if (((double) textBoundingRect.width()) <= d) {
                    break;
                }
                length--;
                this.m_caption1.setText(str2.substring(0, length));
                textBoundingRect = this.m_caption1.getTextBoundingRect();
            }
            if (length < str2.length()) {
                this.m_caption1.setText(new StringBuilder(str2).substring(0, length - 1) + BaseDrawConfig.ELLIPSIS);
                RectF textBoundingRect2 = this.m_caption1.getTextBoundingRect();
                while (((double) textBoundingRect2.width()) > d) {
                    length--;
                    this.m_caption1.setText(str2.substring(0, length) + BaseDrawConfig.ELLIPSIS);
                    textBoundingRect2 = this.m_caption1.getTextBoundingRect();
                }
                this.m_caption1.setText(new StringBuilder(str2).substring(0, length - 1) + BaseDrawConfig.ELLIPSIS);
            }
        }
    }

    private void autoWrapText2() {
        String str;
        double d;
        if (this.m_caption2 != null && (str = this.m_caption2Text) != null && !str.equals("")) {
            this.m_caption2.setText(this.m_caption2Text);
            RectF textBoundingRect = this.m_caption2.getTextBoundingRect();
            int i = this.m_timeline.getVideoRes().imageWidth;
            String str2 = this.m_caption2Text;
            int length = str2.length();
            while (true) {
                d = ((double) i) * 0.888888d;
                if (((double) textBoundingRect.width()) <= d) {
                    break;
                }
                length--;
                this.m_caption2.setText(str2.substring(0, length));
                textBoundingRect = this.m_caption2.getTextBoundingRect();
            }
            if (length < str2.length()) {
                this.m_caption2.setText(new StringBuilder(str2).substring(0, length - 1) + BaseDrawConfig.ELLIPSIS);
                RectF textBoundingRect2 = this.m_caption2.getTextBoundingRect();
                while (((double) textBoundingRect2.width()) > d) {
                    length--;
                    this.m_caption2.setText(str2.substring(0, length) + BaseDrawConfig.ELLIPSIS);
                    textBoundingRect2 = this.m_caption2.getTextBoundingRect();
                }
                this.m_caption2.setText(new StringBuilder(str2).substring(0, length - 1) + BaseDrawConfig.ELLIPSIS);
            }
        }
    }

    private long calcMaxTimeLineDuration(NvsThemeAsset nvsThemeAsset) {
        int size = nvsThemeAsset.m_musicPoints.size();
        if (this.m_inputIamgeInfo.size() <= size) {
            return -1;
        }
        int i = size - 1;
        long j = ((long) nvsThemeAsset.m_musicPoints.get(i).cutPoint) + this.timeBase;
        if (j < 90000) {
            long j2 = 90000 - j;
            int i2 = size;
            for (int i3 = 0; i3 < size; i3++) {
                i2++;
                if (((long) nvsThemeAsset.m_musicPoints.get(i).cutPoint) > j2) {
                    break;
                }
            }
            if (i2 >= this.m_inputIamgeInfo.size()) {
                return -1;
            }
        }
        return NVS_MAX_TIME_LINE_LENGTH;
    }

    private long calcMaxTotalTime() {
        ArrayList<NvsMusicPointDesc> arrayList;
        long j = this.m_maxTotalTime;
        NvsThemeAsset nvsThemeAsset = this.mThemeAssetMap.get(this.m_themeAssetID);
        if (nvsThemeAsset == null) {
            return j;
        }
        int i = this.m_selectedExtMusicIdx;
        if (i < 0 || i >= this.mMusicFileList.size()) {
            arrayList = nvsThemeAsset.m_musicPoints;
        } else {
            arrayList = this.mMusicFileList.get(this.m_selectedExtMusicIdx).pointsDesc;
        }
        if (arrayList == null) {
            return j;
        }
        if (this.m_inputIamgeInfo.size() <= arrayList.size()) {
            return (long) (arrayList.get(this.m_inputIamgeInfo.size() - 1).cutPoint * 1000);
        }
        return NVS_MAX_TIME_LINE_LENGTH;
    }

    private void changeLocalMusic(String str, long j, long j2) {
        this.m_selectedExtMusicIdx = -1;
        this.m_selectedLocalMusic = str;
        this.m_selectedLocalMusicStart = j;
        this.m_selectedLocalMusicEnd = j2;
        reBuildTimeLineExt(-1);
        this.m_maxTotalTime = calcMaxTotalTime();
    }

    private boolean checkUpdateAsset(String str, String str2, int i) {
        if (str == null || str2 == null) {
            return false;
        }
        if (this.m_streamingContext == null) {
            this.m_streamingContext = NvsStreamingContext.getInstance();
        }
        NvsStreamingContext nvsStreamingContext = this.m_streamingContext;
        if (nvsStreamingContext != null && nvsStreamingContext.getAssetPackageManager().getAssetPackageVersionFromAssetPackageFilePath(str2) > this.m_streamingContext.getAssetPackageManager().getAssetPackageVersion(str, i)) {
            return true;
        }
        return false;
    }

    private void cleanUpTimeLine(NvsTimeline nvsTimeline) {
        nvsTimeline.removeCurrentTheme();
        nvsTimeline.removeTimelineVideoFx(this.m_endingFx);
        nvsTimeline.removeCaption(this.m_caption1);
        nvsTimeline.removeCaption(this.m_caption2);
        int videoTrackCount = nvsTimeline.videoTrackCount();
        for (int i = 0; i < videoTrackCount; i++) {
            nvsTimeline.removeVideoTrack(i);
        }
        int audioTrackCount = nvsTimeline.audioTrackCount();
        for (int i2 = 0; i2 < audioTrackCount; i2++) {
            nvsTimeline.removeAudioTrack(i2);
        }
        nvsTimeline.setThemeMusicVolumeGain(1.0f, 1.0f);
    }

    private String getAssetPath(JSONObject jSONObject, String str, String str2, boolean z) {
        String str3;
        String str4;
        try {
            str3 = jSONObject.getString(str);
        } catch (JSONException e) {
            e.printStackTrace();
            str3 = null;
        }
        if (str3 == null || str3.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            str4 = "";
        } else {
            str4 = StoryBoardUtils.ASSETS_PATH_HEAD;
        }
        return fu.a(sb, str4, str2, "/", str3);
    }

    private int getClipCountInDuation(ArrayList<NvsMusicPointDesc> arrayList, long j) {
        int size = arrayList.size();
        if (size < 1) {
            return getMinImgCount();
        }
        if (j > ((long) (arrayList.get(size - 1).cutPoint * 1000))) {
            return arrayList.size() + 1;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            if (((long) (arrayList.get(size2).cutPoint * 1000)) <= (this.timeBase + j) - 1) {
                return size2 + 1;
            }
        }
        return size;
    }

    private String getLicFilePath(String str) {
        String[] split = str.split("\\.");
        if (split.length == 0) {
            return null;
        }
        return split[0] + ".lic";
    }

    private int getMaxImgCount() {
        return 41;
    }

    private int getMinImgCount() {
        if (this.m_inputIamgeInfo.isEmpty() || !this.m_inputIamgeInfo.get(0).isCover) {
            return 5;
        }
        return 6;
    }

    private ArrayList<NvsImageFileDesc> getRebuildFileList(ArrayList<NvsImageFileDesc> arrayList, ArrayList<NvsMusicPointDesc> arrayList2, int i) {
        int i2;
        int i3;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList<NvsImageFileDesc> arrayList5 = new ArrayList<>();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            NvsImageFileDesc nvsImageFileDesc = arrayList.get(i4);
            if (nvsImageFileDesc.show) {
                if (nvsImageFileDesc.alternative) {
                    arrayList6.add(nvsImageFileDesc);
                } else {
                    arrayList5.add(nvsImageFileDesc);
                }
            } else if (nvsImageFileDesc.alternative) {
                arrayList8.add(nvsImageFileDesc);
            } else {
                arrayList7.add(nvsImageFileDesc);
            }
            if (nvsImageFileDesc.alternative) {
                arrayList4.add(nvsImageFileDesc);
            } else {
                arrayList3.add(nvsImageFileDesc);
            }
        }
        if (i > arrayList2.size()) {
            i = arrayList2.size() + 1;
        }
        if (i > getMaxImgCount()) {
            i = getMaxImgCount();
        }
        int size = arrayList6.size() + arrayList5.size();
        new ArrayList();
        if (i < 0 || size == i) {
            arrayList5.addAll(arrayList6);
            sortFileList(arrayList5);
            return arrayList5;
        }
        if (i > size) {
            int i5 = i - size;
            NvsParseHelper.sortFileByScore(arrayList7);
            NvsParseHelper.sortFileByScore(arrayList8);
            if (i5 > arrayList7.size()) {
                i3 = arrayList7.size();
            } else {
                i3 = i5;
            }
            for (int i6 = 0; i6 < i3; i6++) {
                NvsImageFileDesc nvsImageFileDesc2 = (NvsImageFileDesc) arrayList7.get(i6);
                nvsImageFileDesc2.show = true;
                arrayList5.add(nvsImageFileDesc2);
            }
            int size2 = i5 - arrayList7.size();
            if (size2 > arrayList8.size()) {
                size2 = arrayList8.size();
            }
            for (int i7 = 0; i7 < size2; i7++) {
                NvsImageFileDesc nvsImageFileDesc3 = (NvsImageFileDesc) arrayList8.get(i7);
                nvsImageFileDesc3.show = true;
                arrayList6.add(nvsImageFileDesc3);
            }
        } else {
            int i8 = size - i;
            NvsParseHelper.sortFileByScore(arrayList5);
            NvsParseHelper.sortFileByScore(arrayList6);
            if (i8 > arrayList6.size()) {
                i2 = arrayList6.size();
            } else {
                i2 = i8;
            }
            int size3 = i8 - arrayList6.size();
            if (size3 > arrayList5.size()) {
                size3 = arrayList5.size();
            }
            boolean z = false;
            for (int i9 = i2 - 1; i9 >= 0; i9--) {
                NvsImageFileDesc nvsImageFileDesc4 = (NvsImageFileDesc) arrayList6.get(i9);
                if (nvsImageFileDesc4.isCover) {
                    z = true;
                } else {
                    nvsImageFileDesc4.show = false;
                    arrayList6.remove(i9);
                }
            }
            if (!arrayList6.isEmpty() && z) {
                ((NvsImageFileDesc) q93.a(arrayList6, 1)).show = false;
                arrayList6.remove(arrayList6.size() - 1);
                z = false;
            }
            for (int i10 = size3 - 1; i10 >= 0; i10--) {
                NvsImageFileDesc nvsImageFileDesc5 = arrayList5.get(i10);
                if (nvsImageFileDesc5.isCover) {
                    z = true;
                } else {
                    nvsImageFileDesc5.show = false;
                    arrayList5.remove(i10);
                }
            }
            if (!arrayList5.isEmpty() && z) {
                ((NvsImageFileDesc) q93.a(arrayList5, 1)).show = false;
                arrayList5.remove(arrayList5.size() - 1);
            }
        }
        arrayList5.addAll(arrayList6);
        sortFileList(arrayList5);
        return arrayList5;
    }

    private String getTransId(String str, NvsThemeAsset nvsThemeAsset) {
        if (nvsThemeAsset == null || nvsThemeAsset.m_transIDList == null) {
            return null;
        }
        for (int i = 0; i < nvsThemeAsset.m_transIDList.size(); i++) {
            String sb = nvsThemeAsset.m_transIDList.get(i).toString();
            if (sb.contains(str.replace(".videotransition", ""))) {
                return sb;
            }
        }
        return null;
    }

    private StringBuilder installAssetToContext(String str, boolean z) {
        int i;
        int i2;
        if (this.m_streamingContext == null || str == null) {
            return null;
        }
        String licFilePath = getLicFilePath(str);
        if (str.contains(".captionstyle")) {
            i = 2;
        } else {
            if (str.contains(".videofx")) {
                i2 = 0;
            } else if (str.contains(".videotransition")) {
                i2 = 1;
            } else {
                i2 = 4;
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder();
        if (!z) {
            int installAssetPackage = this.m_streamingContext.getAssetPackageManager().installAssetPackage(str, licFilePath, i, true, sb);
            if (installAssetPackage != 0 && installAssetPackage != 2) {
                Log.d(TAG, "Failed to install package!");
                return null;
            } else if (installAssetPackage == 2 && checkUpdateAsset(sb.toString(), str, i) && this.m_streamingContext.getAssetPackageManager().upgradeAssetPackage(str, licFilePath, i, true, sb) != 0) {
                Log.d(TAG, "Failed to upgrade package!");
                return null;
            }
        } else if (this.m_streamingContext.getAssetPackageManager().upgradeAssetPackage(str, licFilePath, i, true, sb) != 0) {
            Log.d(TAG, "Failed to upgrade package!");
            return null;
        }
        return sb;
    }

    private boolean installThemeAsset(Context context, String str, NvsThemeAsset nvsThemeAsset) {
        boolean z;
        AssetManager assetManager;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z2;
        if (this.m_streamingContext == null) {
            this.m_streamingContext = NvsStreamingContext.getInstance();
        }
        if (this.m_streamingContext == null) {
            return false;
        }
        if (context == null) {
            z = true;
        } else {
            z = false;
        }
        String a2 = eq.a(str, "/info.json");
        AssetManager assetManager2 = null;
        if (z) {
            assetManager = null;
        } else {
            assetManager = context.getAssets();
        }
        String readJson = Utils.readJson(a2, assetManager);
        if (readJson == null) {
            Log.d(TAG, "read theme info json file error!");
            return false;
        }
        NvsThemeAsset nvsThemeAsset2 = new NvsThemeAsset();
        nvsThemeAsset2.isDownload = z;
        try {
            JSONObject jSONObject = new JSONObject(readJson);
            String assetPath = getAssetPath(jSONObject, "theme", str, z);
            if (nvsThemeAsset == null) {
                str2 = null;
            } else {
                str2 = nvsThemeAsset.m_themeId.toString();
            }
            StringBuilder installAssetToContext = installAssetToContext(assetPath, checkUpdateAsset(str2, assetPath, 4));
            nvsThemeAsset2.m_themeId = installAssetToContext;
            if (installAssetToContext == null) {
                Log.d(TAG, "Failed to install theme package!");
                return false;
            }
            String assetPath2 = getAssetPath(jSONObject, "captionstyle1", str, z);
            if (nvsThemeAsset == null) {
                str3 = null;
            } else {
                str3 = nvsThemeAsset.m_captionStyleId1.toString();
            }
            StringBuilder installAssetToContext2 = installAssetToContext(assetPath2, checkUpdateAsset(str3, assetPath2, 2));
            nvsThemeAsset2.m_captionStyleId1 = installAssetToContext2;
            if (installAssetToContext2 == null) {
                Log.d(TAG, "Failed to install captionStyle 1 package!");
                return false;
            }
            String assetPath3 = getAssetPath(jSONObject, "captionstyle2", str, z);
            if (nvsThemeAsset == null) {
                str4 = null;
            } else {
                str4 = nvsThemeAsset.m_captionStyleId2.toString();
            }
            StringBuilder installAssetToContext3 = installAssetToContext(assetPath3, checkUpdateAsset(str4, assetPath3, 2));
            nvsThemeAsset2.m_captionStyleId2 = installAssetToContext3;
            if (installAssetToContext3 == null) {
                Log.d(TAG, "Failed to install captionStyle 2 package!");
                return false;
            }
            String assetPath4 = getAssetPath(jSONObject, "endingVideoFX", str, z);
            if (nvsThemeAsset == null) {
                str5 = null;
            } else {
                str5 = nvsThemeAsset.m_endingFxId.toString();
            }
            StringBuilder installAssetToContext4 = installAssetToContext(assetPath4, checkUpdateAsset(str5, assetPath4, 0));
            nvsThemeAsset2.m_endingFxId = installAssetToContext4;
            if (installAssetToContext4 == null) {
                Log.d(TAG, "Failed to install video fx package!");
                return false;
            }
            String str7 = str + "/" + jSONObject.getString("musicrhythm");
            if (!z) {
                assetManager2 = context.getAssets();
            }
            String readJson2 = Utils.readJson(str7, assetManager2);
            if (readJson2 != null) {
                nvsThemeAsset2.m_musicPoints = NvsParseHelper.readMusicPoint(readJson2);
            }
            if (jSONObject.has("transition")) {
                JSONArray jSONArray = jSONObject.getJSONArray("transition");
                for (int i = 0; i < jSONArray.length(); i++) {
                    String string = jSONArray.getString(i);
                    if (string != null) {
                        StringBuilder sb = new StringBuilder();
                        if (z) {
                            str6 = "";
                        } else {
                            str6 = StoryBoardUtils.ASSETS_PATH_HEAD;
                        }
                        sb.append(str6);
                        sb.append(str);
                        sb.append("/");
                        sb.append(string);
                        String sb2 = sb.toString();
                        if (nvsThemeAsset != null) {
                            z2 = checkUpdateAsset(getTransId(string, nvsThemeAsset), sb2, 1);
                        } else {
                            z2 = false;
                        }
                        StringBuilder installAssetToContext5 = installAssetToContext(sb2, z2);
                        if (installAssetToContext5 != null) {
                            nvsThemeAsset2.m_transIDList.add(installAssetToContext5);
                        }
                    }
                }
            }
            if (nvsThemeAsset != null) {
                this.mThemeAssetMap.remove(nvsThemeAsset);
            }
            this.mThemeAssetMap.put(str, nvsThemeAsset2);
            return true;
        } catch (JSONException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void reBuildTimeLine(NvsTimeline nvsTimeline, NvsThemeAsset nvsThemeAsset, ArrayList<NvsImageFileDesc> arrayList, long j, NvsMusicFileDesc nvsMusicFileDesc) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ArrayList<NvsImageFileDesc> arrayList2;
        int i2;
        NvsMusicPointDesc nvsMusicPointDesc;
        NvsMusicPointDesc nvsMusicPointDesc2;
        if (!(nvsTimeline == null || nvsThemeAsset == null || arrayList == null)) {
            arrayList.size();
            ArrayList<NvsMusicPointDesc> arrayList3 = nvsThemeAsset.m_musicPoints;
            if (nvsMusicFileDesc != null) {
                ArrayList<NvsMusicPointDesc> arrayList4 = nvsMusicFileDesc.pointsDesc;
                if (!(arrayList4 == null || arrayList4.size() <= 0 || nvsMusicFileDesc.musicFile == null)) {
                    arrayList3 = nvsMusicFileDesc.pointsDesc;
                }
                if (nvsMusicFileDesc.jsonFile == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z = true;
            } else {
                z2 = false;
                z = false;
            }
            int i3 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
            if (i3 <= 0 || arrayList3.size() <= 0) {
                i = -1;
            } else {
                i = getClipCountInDuation(arrayList3, j);
            }
            ArrayList<NvsImageFileDesc> rebuildFileList = getRebuildFileList(arrayList, arrayList3, i);
            if (rebuildFileList.size() < 1) {
                Log.e(TAG, "not any show file!");
                return;
            }
            cleanUpTimeLine(nvsTimeline);
            NvsVideoTrack appendVideoTrack = nvsTimeline.appendVideoTrack();
            if (appendVideoTrack == null) {
                Log.e(TAG, "appendVideoTrack failed!");
                return;
            }
            HashMap hashMap = new HashMap();
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (i6 < rebuildFileList.size()) {
                int i7 = (int) this.clipMaxLen;
                if (arrayList3.size() > 0) {
                    if (i6 > 0) {
                        if (i4 >= arrayList3.size()) {
                            i4 = 0;
                        }
                        if (z && i5 >= nvsThemeAsset.m_musicPoints.size()) {
                            i5 = 0;
                        }
                        NvsMusicPointDesc nvsMusicPointDesc3 = arrayList3.get(i4);
                        i4++;
                        if (i4 < arrayList3.size()) {
                            nvsMusicPointDesc = nvsMusicPointDesc3;
                            i7 = (arrayList3.get(i4).cutPoint - nvsMusicPointDesc3.cutPoint) * 1000;
                        } else {
                            nvsMusicPointDesc = nvsMusicPointDesc3;
                            i7 = (int) (NVS_MAX_TIME_LINE_LENGTH - ((long) (nvsMusicPointDesc3.cutPoint * 1000)));
                        }
                        if (i7 <= 0) {
                            arrayList2 = rebuildFileList;
                            i2 = i6;
                            i6 = i2 + 1;
                            rebuildFileList = arrayList2;
                        } else {
                            if (z) {
                                nvsMusicPointDesc2 = nvsThemeAsset.m_musicPoints.get(i5);
                            } else {
                                nvsMusicPointDesc2 = nvsMusicPointDesc;
                            }
                            if (nvsMusicPointDesc2.transNames.size() > 0) {
                                hashMap.put(Integer.valueOf(appendVideoTrack.getClipCount() > 0 ? appendVideoTrack.getClipCount() - 1 : 0), nvsMusicPointDesc2);
                            }
                            i5++;
                        }
                    } else {
                        i7 = arrayList3.get(0).cutPoint * 1000;
                    }
                }
                NvsImageFileDesc nvsImageFileDesc = rebuildFileList.get(i6);
                arrayList2 = rebuildFileList;
                i2 = i6;
                setImageMotion(appendVideoTrack.appendClip(nvsImageFileDesc.filePath, 0, (long) i7), nvsImageFileDesc);
                i5 = i5;
                i6 = i2 + 1;
                rebuildFileList = arrayList2;
            }
            if (i3 > 0) {
                z3 = z;
                if (((double) j) >= (((double) this.timeBase) * 1.5d) + ((double) appendVideoTrack.getDuration())) {
                    z4 = true;
                    setImageMotion(appendVideoTrack.appendClip(((NvsImageFileDesc) q93.a(this.m_inputIamgeInfo, 1)).filePath, 0, j - appendVideoTrack.getDuration()), (NvsImageFileDesc) q93.a(this.m_inputIamgeInfo, 1));
                } else {
                    NvsVideoClip clipByIndex = appendVideoTrack.getClipByIndex(appendVideoTrack.getClipCount() - 1);
                    long outPoint = (j + ((long) ((int) (clipByIndex.getOutPoint() - clipByIndex.getInPoint())))) - appendVideoTrack.getDuration();
                    if (outPoint <= 0) {
                        outPoint = this.timeBase;
                    }
                    clipByIndex.changeTrimOutPoint(outPoint, true);
                    z4 = true;
                }
            } else {
                z3 = z;
                z4 = true;
            }
            nvsTimeline.applyTheme(nvsThemeAsset.m_themeId.toString());
            int i8 = 0;
            while (true) {
                int clipCount = appendVideoTrack.getClipCount();
                int i9 = z4 ? 1 : 0;
                int i10 = z4 ? 1 : 0;
                int i11 = z4 ? 1 : 0;
                int i12 = z4 ? 1 : 0;
                int i13 = z4 ? 1 : 0;
                if (i8 >= clipCount - i9) {
                    break;
                }
                appendVideoTrack.setBuiltinTransition(i8, null);
                i8++;
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                setTrans(appendVideoTrack, (NvsMusicPointDesc) entry.getValue(), nvsThemeAsset, ((Integer) entry.getKey()).intValue());
            }
            if (z3) {
                String str = nvsMusicFileDesc.musicFile;
                if (!z2 && !nvsMusicFileDesc.isDownloadFile) {
                    z4 = false;
                }
                addMusicFile(nvsTimeline, str, z4);
            }
            addCaption(nvsTimeline, nvsThemeAsset);
            addEndingFx(nvsTimeline, nvsThemeAsset);
            if (this.m_selectedMusicType == 0) {
                NvsTimeline nvsTimeline2 = this.m_timeline;
                float f = this.m_musicVolumeGain;
                nvsTimeline2.setThemeMusicVolumeGain(f, f);
            } else {
                NvsAudioTrack audioTrackByIndex = this.m_timeline.getAudioTrackByIndex(0);
                if (audioTrackByIndex != null) {
                    float f2 = this.m_musicVolumeGain;
                    audioTrackByIndex.setVolumeGain(f2, f2);
                }
            }
            nvsTimeline.setAudioFadeOutDuration(this.timeBase * 5);
        }
    }

    private void reBuildTimeLineExt(long j) {
        NvsMusicFileDesc nvsMusicFileDesc;
        NvsMusicFileDesc nvsMusicFileDesc2;
        NvsThemeAsset nvsThemeAsset = this.mThemeAssetMap.get(this.m_themeAssetID);
        if (nvsThemeAsset != null) {
            int i = this.m_selectedExtMusicIdx;
            if (i >= 0 && i < this.mMusicFileList.size()) {
                nvsMusicFileDesc2 = this.mMusicFileList.get(this.m_selectedExtMusicIdx);
            } else if (this.m_selectedLocalMusic != null) {
                nvsMusicFileDesc2 = new NvsMusicFileDesc();
                nvsMusicFileDesc2.musicFile = this.m_selectedLocalMusic;
                nvsMusicFileDesc2.jsonFile = null;
            } else {
                nvsMusicFileDesc = null;
                reBuildTimeLine(this.m_timeline, nvsThemeAsset, this.m_inputIamgeInfo, j, nvsMusicFileDesc);
            }
            nvsMusicFileDesc = nvsMusicFileDesc2;
            reBuildTimeLine(this.m_timeline, nvsThemeAsset, this.m_inputIamgeInfo, j, nvsMusicFileDesc);
        }
    }

    private void setImageMotion(NvsVideoClip nvsVideoClip, NvsImageFileDesc nvsImageFileDesc) {
        RectF rectF;
        RectF rectF2;
        RectF rectF3;
        if (nvsVideoClip != null) {
            NvsAVFileInfo aVFileInfo = this.m_streamingContext.getAVFileInfo(nvsVideoClip.getFilePath());
            if (!nvsImageFileDesc.hasFace || (rectF = nvsImageFileDesc.faceRect) == null) {
                rectF = null;
            }
            if (!nvsImageFileDesc.isCover || (rectF2 = this.coverStartROI) == null || (rectF3 = this.coverEndROI) == null) {
                Utils.setImageMotion(nvsVideoClip, aVFileInfo.getVideoStreamDimension(0), aVFileInfo.getVideoStreamRotation(0), rectF);
            } else {
                nvsVideoClip.setImageMotionROI(rectF2, rectF3);
                nvsVideoClip.setImageMotionMode(2);
            }
            nvsVideoClip.setSourceBackgroundMode(1);
        }
    }

    private void setTrans(NvsVideoTrack nvsVideoTrack, NvsMusicPointDesc nvsMusicPointDesc, NvsThemeAsset nvsThemeAsset, int i) {
        NvsVideoTransition nvsVideoTransition;
        int nextInt = new Random().nextInt(nvsMusicPointDesc.transNames.size());
        if (nextInt > nvsMusicPointDesc.transNames.size() - 1) {
            nextInt = nvsMusicPointDesc.transNames.size() - 1;
        }
        int i2 = 0;
        if (nextInt < 0) {
            nextInt = 0;
        }
        String str = nvsMusicPointDesc.transNames.get(nextInt);
        if (str.length() > 30) {
            while (true) {
                if (i2 >= nvsThemeAsset.m_transIDList.size()) {
                    nvsVideoTransition = null;
                    break;
                }
                String sb = nvsThemeAsset.m_transIDList.get(i2).toString();
                if (sb.contains(str)) {
                    nvsVideoTransition = nvsVideoTrack.setPackagedTransition(i, sb);
                    break;
                }
                i2++;
            }
        } else {
            nvsVideoTransition = nvsVideoTrack.setBuiltinTransition(i, str);
        }
        if (nvsVideoTransition != null) {
            nvsVideoTransition.setVideoTransitionDurationScaleFactor(((float) nvsMusicPointDesc.transLen) / 1000.0f);
        }
    }

    private void sortFileList(ArrayList<NvsImageFileDesc> arrayList) {
        NvsImageFileDesc nvsImageFileDesc;
        if (arrayList != null && arrayList.size() >= 1) {
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    nvsImageFileDesc = null;
                    i = 0;
                    break;
                } else if (arrayList.get(i).isCover) {
                    nvsImageFileDesc = arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            if (nvsImageFileDesc != null) {
                arrayList.remove(i);
            }
            NvsParseHelper.sortFileByName(arrayList);
            NvsParseHelper.sortFileByModifyTime(arrayList);
            if (nvsImageFileDesc != null) {
                arrayList.add(0, nvsImageFileDesc);
            }
        }
    }

    public boolean applyCover(NvsImageFileDesc nvsImageFileDesc) {
        NvsVideoTrack videoTrackByIndex;
        NvsVideoClip clipByIndex;
        if (this.m_inputIamgeInfo.size() < 1) {
            return false;
        }
        int i = -1;
        for (int i2 = 0; i2 < this.m_inputIamgeInfo.size(); i2++) {
            if (this.m_inputIamgeInfo.get(i2).isCover) {
                i = i2;
            }
        }
        if (nvsImageFileDesc != null) {
            NvsImageFileDesc copy = nvsImageFileDesc.copy();
            copy.isCover = true;
            copy.show = true;
            if (i > -1) {
                this.m_inputIamgeInfo.set(i, copy);
            } else {
                this.m_inputIamgeInfo.add(0, copy);
            }
        } else if (i == -1) {
            return false;
        } else {
            this.m_inputIamgeInfo.remove(i);
            i = -1;
        }
        long duration = this.m_timeline.getDuration();
        if (duration > this.timeLineMaxLen || i == -1) {
            duration = -1;
        }
        this.coverStartROI = null;
        this.coverEndROI = null;
        reBuildTimeLineExt(duration);
        this.m_maxTotalTime = calcMaxTotalTime();
        for (int i3 = 0; i3 < this.m_inputIamgeInfo.size(); i3++) {
            if (this.m_inputIamgeInfo.get(i3).isCover) {
                i = i3;
            }
        }
        if (!(i <= -1 || (videoTrackByIndex = this.m_timeline.getVideoTrackByIndex(0)) == null || (clipByIndex = videoTrackByIndex.getClipByIndex(0)) == null)) {
            this.coverStartROI = clipByIndex.getStartROI();
            this.coverEndROI = clipByIndex.getEndROI();
        }
        return true;
    }

    public boolean applyTimelineTheme(String str, boolean z) {
        Context context;
        if (this.m_context == null || this.m_inputIamgeInfo.isEmpty() || str == null) {
            Log.d(TAG, "helper need init");
            return false;
        } else if (str.isEmpty()) {
            return false;
        } else {
            NvsThemeAsset nvsThemeAsset = this.mThemeAssetMap.get(str);
            if (z) {
                context = null;
            } else {
                context = this.m_context;
            }
            if (!installThemeAsset(context, str, nvsThemeAsset)) {
                Log.d(TAG, "install theme asset error!, id:".concat(str));
                return false;
            }
            NvsThemeAsset nvsThemeAsset2 = this.mThemeAssetMap.get(str);
            if (nvsThemeAsset2 == null) {
                return false;
            }
            NvsStreamingContext instance = NvsStreamingContext.getInstance();
            if (instance != null) {
                instance.stop();
            }
            this.m_themeAssetID = str;
            this.m_selectedMusicType = 0;
            this.m_selectedExtMusicIdx = -1;
            this.m_musicVolumeGain = 1.0f;
            this.m_selectedLocalMusic = null;
            this.m_selectedLocalMusicStart = -1;
            this.m_selectedLocalMusicEnd = -1;
            this.isRebuildCaptionTrans = false;
            reBuildTimeLine(this.m_timeline, nvsThemeAsset2, this.m_inputIamgeInfo, -1, null);
            this.m_maxTotalTime = calcMaxTotalTime();
            return true;
        }
    }

    public boolean changeCaptionFontByFilePath(String str, int i) {
        String str2;
        NvsTimelineCaption nvsTimelineCaption;
        if (str == null) {
            return false;
        }
        if (i == 0) {
            nvsTimelineCaption = this.m_caption1;
            if (nvsTimelineCaption == null) {
                return false;
            }
            str2 = this.m_caption1Text;
            this.m_caption1FontFile = str;
            this.m_caption1Font = null;
        } else if (i != 1 || (nvsTimelineCaption = this.m_caption2) == null) {
            return false;
        } else {
            str2 = this.m_caption2Text;
            this.m_caption2FontFile = str;
            this.m_caption2Font = null;
        }
        if (nvsTimelineCaption == null) {
            return false;
        }
        nvsTimelineCaption.setFontByFilePath(str);
        changeCaptionText(str2, i);
        return true;
    }

    public boolean changeCaptionFontFamily(String str, int i) {
        String str2;
        NvsTimelineCaption nvsTimelineCaption;
        if (str == null) {
            return false;
        }
        if (i == 0) {
            nvsTimelineCaption = this.m_caption1;
            if (nvsTimelineCaption == null) {
                return false;
            }
            str2 = this.m_caption1Text;
            this.m_caption1Font = str;
            this.m_caption1FontFile = null;
        } else if (i != 1 || (nvsTimelineCaption = this.m_caption2) == null) {
            return false;
        } else {
            str2 = this.m_caption2Text;
            this.m_caption2Font = str;
            this.m_caption2FontFile = null;
        }
        if (nvsTimelineCaption == null) {
            return false;
        }
        nvsTimelineCaption.setFontFamily(str);
        changeCaptionText(str2, i);
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x002c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean changeCaptionFontSize(float r5, int r6) {
        /*
            r4 = this;
            r0 = 1141309440(0x44070000, float:540.0)
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            r1 = 0
            if (r0 <= 0) goto L_0x000f
            java.lang.String r4 = "NvsThemeHelper"
            java.lang.String r5 = "font size can not be larger than 540!"
            android.util.Log.d(r4, r5)
            return r1
        L_0x000f:
            r0 = 1
            if (r6 == 0) goto L_0x001e
            if (r6 == r0) goto L_0x0015
            return r1
        L_0x0015:
            com.meicam.sdk.NvsTimelineCaption r2 = r4.m_caption2
            if (r2 == 0) goto L_0x0027
            java.lang.String r3 = r4.m_caption2Text
            r4.m_caption2FontSize = r5
            goto L_0x002a
        L_0x001e:
            com.meicam.sdk.NvsTimelineCaption r2 = r4.m_caption1
            if (r2 == 0) goto L_0x0027
            java.lang.String r3 = r4.m_caption1Text
            r4.m_caption1FontSize = r5
            goto L_0x002a
        L_0x0027:
            r2 = 0
            java.lang.String r3 = ""
        L_0x002a:
            if (r2 != 0) goto L_0x002d
            return r1
        L_0x002d:
            r2.setFontSize(r5)
            r4.changeCaptionText(r3, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.meicam.themehelper.NvsThemeHelper.changeCaptionFontSize(float, int):boolean");
    }

    public boolean changeCaptionFontWeight(int i, int i2) {
        String str;
        NvsTimelineCaption nvsTimelineCaption;
        if (i < 0) {
            return false;
        }
        if (i2 == 0) {
            nvsTimelineCaption = this.m_caption1;
            if (nvsTimelineCaption == null) {
                return false;
            }
            str = this.m_caption1Text;
            this.m_caption1FontWeight = i;
        } else if (i2 != 1 || (nvsTimelineCaption = this.m_caption2) == null) {
            return false;
        } else {
            str = this.m_caption2Text;
            this.m_caption2FontWeight = i;
        }
        if (nvsTimelineCaption == null) {
            return false;
        }
        nvsTimelineCaption.setWeight(i);
        changeCaptionText(str, i2);
        return true;
    }

    public boolean changeCaptionText(String str, int i) {
        NvsTimelineCaption nvsTimelineCaption;
        if (str == null) {
            return false;
        }
        if (i == 0) {
            NvsTimelineCaption nvsTimelineCaption2 = this.m_caption1;
            if (nvsTimelineCaption2 == null) {
                return false;
            }
            this.m_caption1Text = str;
            nvsTimelineCaption2.setText(str);
            autoWrapText1();
        } else if (i != 1 || (nvsTimelineCaption = this.m_caption2) == null) {
            return false;
        } else {
            this.m_caption2Text = str;
            nvsTimelineCaption.setText(str);
            autoWrapText2();
        }
        return true;
    }

    public boolean changeLetterSpacing(float f, int i) {
        NvsTimelineCaption nvsTimelineCaption;
        if (f <= 0.0f) {
            return false;
        }
        if (i == 0) {
            NvsTimelineCaption nvsTimelineCaption2 = this.m_caption1;
            if (nvsTimelineCaption2 == null) {
                return false;
            }
            this.m_caption1LetterSpacing = f;
            nvsTimelineCaption2.setLetterSpacing(f);
            autoWrapText1();
        } else if (i != 1 || (nvsTimelineCaption = this.m_caption2) == null) {
            return false;
        } else {
            this.m_caption2LetterSpacing = f;
            nvsTimelineCaption.setLetterSpacing(f);
            autoWrapText2();
        }
        return true;
    }

    public boolean changeMusic(String str, int i, long j, long j2) {
        NvsMusicFileDesc nvsMusicFileDesc;
        boolean z;
        AssetManager assetManager;
        if (this.mMusicFileList == null || str == null) {
            return false;
        }
        NvsStreamingContext instance = NvsStreamingContext.getInstance();
        if (instance != null) {
            instance.stop();
        }
        this.m_selectedMusicType = i;
        this.m_musicVolumeGain = 1.0f;
        if (i == 0) {
            this.m_selectedExtMusicIdx = -1;
        } else if (i != 1) {
            if (i != 2) {
                return false;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= this.mMusicFileList.size()) {
                    nvsMusicFileDesc = null;
                    break;
                }
                nvsMusicFileDesc = this.mMusicFileList.get(i2);
                if (nvsMusicFileDesc.id.equals(str)) {
                    this.m_selectedExtMusicIdx = i2;
                    break;
                }
                i2++;
            }
            if (nvsMusicFileDesc == null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                nvsMusicFileDesc = new NvsMusicFileDesc();
                nvsMusicFileDesc.musicFile = str;
                nvsMusicFileDesc.jsonFile = str.substring(0, str.lastIndexOf(".")) + ".json";
                nvsMusicFileDesc.id = str;
                nvsMusicFileDesc.displayName = str;
                nvsMusicFileDesc.isDownloadFile = true;
            }
            if (nvsMusicFileDesc.pointsDesc.size() <= 0) {
                String str2 = nvsMusicFileDesc.jsonFile;
                if (z) {
                    assetManager = null;
                } else {
                    assetManager = this.m_context.getAssets();
                }
                String readJson = Utils.readJson(str2, assetManager);
                if (readJson != null) {
                    nvsMusicFileDesc.pointsDesc = NvsParseHelper.readMusicPoint(readJson);
                }
            }
            if (z) {
                this.mMusicFileList.add(nvsMusicFileDesc);
                this.m_selectedExtMusicIdx = this.mMusicFileList.size() - 1;
            }
        } else if (j2 - j < this.timeBase * 2) {
            Log.d(TAG, "Music duration can not be less than 2s!");
            return false;
        } else {
            changeLocalMusic(str, j, j2);
            return true;
        }
        this.m_selectedLocalMusic = null;
        this.m_selectedLocalMusicStart = -1;
        this.m_selectedLocalMusicEnd = -1;
        reBuildTimeLineExt(-1);
        this.m_maxTotalTime = calcMaxTotalTime();
        return true;
    }

    public boolean changeMusicVolumeGain(float f) {
        int i = this.m_selectedMusicType;
        if (i == 0) {
            this.m_timeline.setThemeMusicVolumeGain(f, f);
        } else if (i != 1 && i != 2) {
            return false;
        } else {
            NvsAudioTrack audioTrackByIndex = this.m_timeline.getAudioTrackByIndex(0);
            if (audioTrackByIndex != null) {
                audioTrackByIndex.setVolumeGain(f, f);
            }
        }
        this.m_musicVolumeGain = f;
        return true;
    }

    public boolean changeTimelineDuration(long j) {
        if (j <= 0) {
            return false;
        }
        reBuildTimeLineExt(j);
        return true;
    }

    public boolean deleteClip(String str) {
        ArrayList<NvsImageFileDesc> arrayList = this.m_inputIamgeInfo;
        if (arrayList == null || str == null) {
            Log.d(TAG, "invalid file!");
            return false;
        } else if (arrayList.size() <= getMinImgCount()) {
            return false;
        } else {
            ArrayList<NvsImageFileDesc> arrayList2 = new ArrayList<>();
            for (int i = 0; i < this.m_inputIamgeInfo.size(); i++) {
                NvsImageFileDesc nvsImageFileDesc = this.m_inputIamgeInfo.get(i);
                if (!nvsImageFileDesc.filePath.contains(str)) {
                    arrayList2.add(nvsImageFileDesc);
                } else if (nvsImageFileDesc.alternative && j5i.a(str)) {
                    nvsImageFileDesc.show = false;
                    arrayList2.add(nvsImageFileDesc);
                }
            }
            this.m_inputIamgeInfo = arrayList2;
            reBuildTimeLineExt(-1);
            this.m_maxTotalTime = calcMaxTotalTime();
            return true;
        }
    }

    public String getCaptionText(int i) {
        String str;
        if (i == 0) {
            if (this.m_caption1 != null) {
                str = this.m_caption1Text;
            }
            str = "";
        } else {
            if (this.m_caption2 != null) {
                str = this.m_caption2Text;
            }
            str = "";
        }
        return str.replaceAll("\n", "");
    }

    public NvsImageFileDesc getCover() {
        ArrayList<NvsImageFileDesc> arrayList = this.m_inputIamgeInfo;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        NvsImageFileDesc nvsImageFileDesc = this.m_inputIamgeInfo.get(0);
        if (nvsImageFileDesc.isCover) {
            return nvsImageFileDesc;
        }
        return null;
    }

    public NvsMusicSelected getCurrentMusicSelected() {
        if (this.mMusicFileList == null) {
            return null;
        }
        NvsMusicSelected nvsMusicSelected = new NvsMusicSelected();
        nvsMusicSelected.selectedType = 0;
        nvsMusicSelected.selectedDesc = this.m_themeAssetID;
        int i = this.m_selectedExtMusicIdx;
        if (i >= 0) {
            nvsMusicSelected.selectedType = 2;
            nvsMusicSelected.selectedDesc = this.mMusicFileList.get(i).id;
        } else {
            String str = this.m_selectedLocalMusic;
            if (str != null) {
                nvsMusicSelected.selectedType = 1;
                nvsMusicSelected.selectedDesc = str;
            }
        }
        return nvsMusicSelected;
    }

    public String getCurrentThemeName() {
        return this.m_themeAssetID;
    }

    public float getLetterSpacing(int i) {
        NvsTimelineCaption nvsTimelineCaption;
        if (i == 0) {
            NvsTimelineCaption nvsTimelineCaption2 = this.m_caption1;
            if (nvsTimelineCaption2 == null) {
                return 100.0f;
            }
            return nvsTimelineCaption2.getLetterSpacing();
        } else if (i == 1 && (nvsTimelineCaption = this.m_caption2) != null) {
            return nvsTimelineCaption.getLetterSpacing();
        } else {
            return 100.0f;
        }
    }

    public long getMinTotalTime() {
        ArrayList<NvsMusicPointDesc> arrayList;
        int minImgCount;
        NvsThemeAsset nvsThemeAsset = this.mThemeAssetMap.get(this.m_themeAssetID);
        if (nvsThemeAsset == null) {
            return 0;
        }
        int i = this.m_selectedExtMusicIdx;
        if (i < 0 || i >= this.mMusicFileList.size() ? (arrayList = nvsThemeAsset.m_musicPoints) == null : (arrayList = this.mMusicFileList.get(this.m_selectedExtMusicIdx).pointsDesc) == null) {
            arrayList = null;
        }
        long j = this.timeBase * 10;
        if (arrayList != null && arrayList.size() >= (minImgCount = getMinImgCount())) {
            j = (long) (arrayList.get(minImgCount - 1).cutPoint * 1000);
        }
        long j2 = this.timeBase;
        return ((j + ((long) (((double) j2) * 0.5d))) / j2) * j2;
    }

    public int getPhotoCount() {
        NvsTimeline nvsTimeline = this.m_timeline;
        int i = 0;
        if (nvsTimeline == null) {
            return 0;
        }
        NvsVideoTrack videoTrackByIndex = nvsTimeline.getVideoTrackByIndex(0);
        int i2 = 0;
        while (i < videoTrackByIndex.getClipCount()) {
            NvsVideoClip clipByIndex = videoTrackByIndex.getClipByIndex(i);
            i2 = (int) ((clipByIndex.getOutPoint() - clipByIndex.getInPoint()) + ((long) i2));
            if (((long) i2) >= this.m_timeline.getDuration()) {
                break;
            }
            i++;
        }
        return i + 1;
    }

    public ArrayList<NvsMusicFileDesc> getReplaceableMusicList() {
        return this.mMusicFileList;
    }

    public ArrayList<String> getTimelineClipPaths() {
        NvsTimeline nvsTimeline = this.m_timeline;
        if (nvsTimeline == null) {
            return null;
        }
        int i = 0;
        NvsVideoTrack videoTrackByIndex = nvsTimeline.getVideoTrackByIndex(0);
        if (videoTrackByIndex == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        if (getCover() != null) {
            i = 1;
        }
        while (i < videoTrackByIndex.getClipCount()) {
            NvsVideoClip clipByIndex = videoTrackByIndex.getClipByIndex(i);
            if (clipByIndex != null) {
                arrayList.add(clipByIndex.getFilePath());
            }
            i++;
        }
        return arrayList;
    }

    public long getmaxTotalTime() {
        return this.m_maxTotalTime;
    }

    public boolean initHelper(Context context, NvsTimeline nvsTimeline, ArrayList<NvsImageFileDesc> arrayList) {
        this.m_context = context;
        if (context == null) {
            Log.d(TAG, "Context can not be NULL");
            return false;
        } else if (nvsTimeline == null) {
            Log.d(TAG, "timeline can not be NULL");
            return false;
        } else if (arrayList == null || arrayList.size() < 1) {
            Log.d(TAG, "file list is empty");
            return false;
        } else {
            this.m_inputIamgeInfo = arrayList;
            this.m_timeline = nvsTimeline;
            ArrayList<NvsMusicFileDesc> readMusicFileList = NvsParseHelper.readMusicFileList(this.m_context, "music");
            this.mMusicFileList = readMusicFileList;
            if (readMusicFileList == null) {
                Log.d(TAG, "MusicFileList is null");
                return false;
            } else if (!readMusicFileList.isEmpty()) {
                return true;
            } else {
                Log.d(TAG, "MusicFileList is empty");
                return false;
            }
        }
    }

    public boolean insertClip(ArrayList<NvsImageFileDesc> arrayList) {
        boolean z;
        if (this.m_inputIamgeInfo == null || arrayList == null || arrayList.size() == 0) {
            Log.d(TAG, "invalid clip!");
            return false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            NvsImageFileDesc nvsImageFileDesc = arrayList.get(i);
            if (nvsImageFileDesc.alternative) {
                int i2 = 0;
                while (true) {
                    if (i2 >= this.m_inputIamgeInfo.size()) {
                        z = false;
                        break;
                    }
                    NvsImageFileDesc nvsImageFileDesc2 = this.m_inputIamgeInfo.get(i2);
                    if (nvsImageFileDesc2.filePath.contains(nvsImageFileDesc.filePath)) {
                        Log.d(TAG, "exist file!");
                        nvsImageFileDesc2.show = true;
                        z = true;
                        break;
                    }
                    i2++;
                }
                if (!z) {
                    NvsImageFileDesc copy = nvsImageFileDesc.copy();
                    copy.show = true;
                    arrayList2.add(copy);
                }
            } else {
                NvsImageFileDesc copy2 = nvsImageFileDesc.copy();
                copy2.show = true;
                arrayList2.add(copy2);
            }
        }
        this.m_inputIamgeInfo.addAll(arrayList2);
        reBuildTimeLineExt(-1);
        this.m_maxTotalTime = calcMaxTotalTime();
        return true;
    }

    public void setCaptionTranslation(PointF pointF, PointF pointF2, boolean z) {
        NvsTimelineCaption nvsTimelineCaption;
        NvsTimelineCaption nvsTimelineCaption2;
        this.isRebuildCaptionTrans = z;
        this.m_caption1Trans = pointF;
        if (!(pointF == null || (nvsTimelineCaption2 = this.m_caption1) == null)) {
            nvsTimelineCaption2.setCaptionTranslation(pointF);
        }
        this.m_caption2Trans = pointF2;
        if (pointF2 != null && (nvsTimelineCaption = this.m_caption2) != null) {
            nvsTimelineCaption.setCaptionTranslation(pointF2);
        }
    }
}
