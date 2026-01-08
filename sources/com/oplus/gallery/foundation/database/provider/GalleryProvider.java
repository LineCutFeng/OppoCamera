package com.oplus.gallery.foundation.database.provider;

import android.annotation.SuppressLint;
import android.content.ContentProvider;
import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.ah0;
import com.oplus.aiunit.vision.ao5;
import com.oplus.aiunit.vision.awb;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.ble;
import com.oplus.aiunit.vision.boa;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.cli;
import com.oplus.aiunit.vision.dej;
import com.oplus.aiunit.vision.edo;
import com.oplus.aiunit.vision.efj;
import com.oplus.aiunit.vision.eyj;
import com.oplus.aiunit.vision.f3o;
import com.oplus.aiunit.vision.f87;
import com.oplus.aiunit.vision.fej;
import com.oplus.aiunit.vision.fgl;
import com.oplus.aiunit.vision.g25;
import com.oplus.aiunit.vision.gej;
import com.oplus.aiunit.vision.gnk;
import com.oplus.aiunit.vision.gtn;
import com.oplus.aiunit.vision.i26;
import com.oplus.aiunit.vision.iej;
import com.oplus.aiunit.vision.ih2;
import com.oplus.aiunit.vision.im8;
import com.oplus.aiunit.vision.is;
import com.oplus.aiunit.vision.iw1;
import com.oplus.aiunit.vision.j3f;
import com.oplus.aiunit.vision.jgh;
import com.oplus.aiunit.vision.jxb;
import com.oplus.aiunit.vision.jzb;
import com.oplus.aiunit.vision.k35;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.ln5;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.mq;
import com.oplus.aiunit.vision.njj;
import com.oplus.aiunit.vision.o2f;
import com.oplus.aiunit.vision.o51;
import com.oplus.aiunit.vision.ot7;
import com.oplus.aiunit.vision.p0d;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.qfk;
import com.oplus.aiunit.vision.rvc;
import com.oplus.aiunit.vision.rw1;
import com.oplus.aiunit.vision.rw8;
import com.oplus.aiunit.vision.rwb;
import com.oplus.aiunit.vision.t5f;
import com.oplus.aiunit.vision.twb;
import com.oplus.aiunit.vision.u7n;
import com.oplus.aiunit.vision.uud;
import com.oplus.aiunit.vision.uw9;
import com.oplus.aiunit.vision.vdj;
import com.oplus.aiunit.vision.w90;
import com.oplus.aiunit.vision.wej;
import com.oplus.aiunit.vision.yj3;
import com.oplus.aiunit.vision.yna;
import com.oplus.aiunit.vision.yr3;
import com.oplus.aiunit.vision.zdj;
import com.oplus.aiunit.vision.zt5;
import com.oplus.aiunit.vision.zu7;
import com.oplus.aiunit.vision.zwj;
import com.oplus.aiunit.vision.zxh;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.foundation.database.provider.GalleryProvider;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class GalleryProvider extends ContentProvider {
    private static final int ALBUM_HIDE_ON_TIME_LINE_PAGE = 96;
    private static final int ALBUM_HIDE_ON_TIME_LINE_PAGE_ID = 97;
    private static final int APPEND_TO_ALBUM = 43;
    private static final int APPEND_TO_ALBUM_ID = 44;
    private static final int BUTTON_CONFIG_RESOURCE = 87;
    private static final int CLOUD_MEDIA = 7;
    private static final int CLOUD_MEDIA_ID = 8;
    private static final int CLOUD_SYNC_ABANDON_DATA = 100;
    private static final int CLOUD_SYNC_ABANDON_DATA_ID = 101;
    public static final int DATABASE_VERSION = 16003003;
    private static final int DOWNLOAD_URL = 53;
    private static final int DOWNLOAD_URL_ID = 54;
    private static final int EDIT_INFO = 83;
    private static final int EDIT_INFO_ID = 84;
    private static final int FESTIVAL = 55;
    private static final int FESTIVAL_ID = 56;
    private static final int FILE_INFO = 68;
    private static final int FILE_INFO_ID = 69;
    private static final int FILTER_LOCAL_VIEW = 79;
    private static final int FILTER_LOCAL_VIEW_ID = 80;
    private static final int GALLERY_MEDIA = 1;
    private static final int GALLERY_MEDIA_ID = 2;
    private static final int GEO_ROUTE = 41;
    private static final int GEO_ROUTE_ID = 42;
    private static final int HIGHLIGHT = 76;
    private static final int HIGHLIGHT_ID = 77;
    private static final int LOCAL_MEDIA = 3;
    private static final int LOCAL_MEDIA_ID = 4;
    private static final int LOCKED_PICTURES = 49;
    private static final int LOCKED_PICTURES_ID = 50;
    private static final String LOG_APPEND_COST = ", cost:";
    private static final int MEMORIES_SET = 9;
    private static final int MEMORIES_SETMAP = 11;
    private static final int MEMORIES_SETMAP_ID = 12;
    private static final int MEMORIES_SETMAP_VIEW = 13;
    private static final int MEMORIES_SETMAP_VIEW_ID = 14;
    private static final int MEMORIES_SET_ID = 10;
    public static final int NOTIFY_NO_DELAY = 32768;
    private static final int OCR_PAGES = 45;
    private static final int OCR_PAGES_ID = 46;
    private static final int OLD_CLOUD_MEDIA = 78;
    private static final int OTHER_ALBUM_SET = 47;
    private static final int OTHER_ALBUM_SET_ID = 48;
    private static final int PERSONAL_INFO_COLLECTION = 85;
    private static final int PERSON_PET_GROUP = 35;
    private static final int PERSON_PET_GROUP_DETAIL_VIEW = 37;
    private static final int PERSON_PET_GROUP_DETAIL_VIEW_ID = 38;
    private static final int PERSON_PET_GROUP_ID = 36;
    private static final int PERSON_PET_GROUP_LIST_VIEW = 39;
    private static final int PERSON_PET_GROUP_LIST_VIEW_ID = 40;
    private static final int PERSON_PET_LIST_VIEW = 33;
    private static final int PERSON_PET_LIST_VIEW_ID = 34;
    private static final int PET = 29;
    private static final int PET_ID = 30;
    private static final int PET_VIEW = 31;
    private static final int PET_VIEW_ID = 32;
    private static final int POI_GRID_ROUTE = 94;
    private static final int POI_GRID_ROUTE_ID = 95;
    private static final int RAW_QUERY = 61;
    private static final int RECYCLE_MEDIA = 5;
    private static final int RECYCLE_MEDIA_ID = 6;
    private static final int SCAN_ABORT_FILE = 27;
    private static final int SCAN_ABORT_FILE_ID = 28;
    private static final int SCAN_CAPTION = 102;
    private static final int SCAN_CAPTION_ID = 103;
    private static final int SCAN_FACE = 15;
    private static final int SCAN_FACE_BACKUP = 17;
    private static final int SCAN_FACE_BACKUP_ID = 18;
    private static final int SCAN_FACE_GROUP_VIEW = 21;
    private static final int SCAN_FACE_GROUP_VIEW_ID = 22;
    private static final int SCAN_FACE_ID = 16;
    private static final int SCAN_FACE_VIEW = 19;
    private static final int SCAN_FACE_VIEW_ID = 20;
    private static final int SCAN_HEALTH = 104;
    private static final int SCAN_HEALTH_ID = 105;
    private static final int SCAN_LABEL = 23;
    private static final int SCAN_LABEL_BACKUP = 25;
    private static final int SCAN_LABEL_BACKUP_ID = 26;
    private static final int SCAN_LABEL_ID = 24;
    private static final int SCAN_MULTI_MODAL = 81;
    private static final int SCAN_MULTI_MODAL_ID = 82;
    private static final int SCAN_OCR_EMBEDDING = 88;
    private static final int SCAN_OCR_EMBEDDING_ID = 89;
    private static final int SCAN_STUDY = 98;
    private static final int SCAN_STUDY_ID = 99;
    private static final int SCAN_TRAVEL = 90;
    private static final int SCAN_TRAVEL_ID = 91;
    private static final int SCAN_TRAVEL_VIEW = 92;
    private static final int SCAN_TRAVEL_VIEW_ID = 93;
    private static final int SCENE_CRASH = 62;
    private static final int SCENE_CRASH_ID = 63;
    private static final int SEARCH_HISTORY = 51;
    private static final int SEARCH_HISTORY_ID = 52;
    private static final int SENIOR_MEDIA = 59;
    private static final int SENIOR_MEDIA_ID = 60;
    private static final int SHARED_ALBUM = 70;
    private static final int SHARED_ALBUM_ID = 71;
    private static final int SHARED_INVITE = 74;
    private static final int SHARED_INVITE_ID = 75;
    private static final int SHARED_MEDIA = 72;
    private static final int SHARED_MEDIA_ID = 73;
    private static final int SIMILAR_FEATURE = 57;
    private static final int SIMILAR_FEATURE_ID = 58;
    private static final String TAG = "g_db.GalleryProvider";
    private static final UriMatcher URI_MATCHER;
    public static final int VERSION_1201 = 1201;
    public static final int VERSION_1202 = 1202;
    public static final int VERSION_1203 = 1203;
    public static final int VERSION_1204 = 1204;
    public static final int VERSION_1205 = 1205;
    public static final int VERSION_1300 = 1300;
    public static final int VERSION_1302 = 1302;
    public static final int VERSION_1303 = 1303;
    public static final int VERSION_1305 = 1305;
    public static final int VERSION_1306 = 1306;
    public static final int VERSION_1307 = 1307;
    public static final int VERSION_1308 = 1308;
    public static final int VERSION_1319 = 1319;
    public static final int VERSION_1320 = 1320;
    public static final int VERSION_1321 = 1321;
    public static final int VERSION_1322 = 1322;
    public static final int VERSION_1323 = 1323;
    public static final int VERSION_1324 = 1324;
    public static final int VERSION_1325 = 1325;
    public static final int VERSION_1500 = 1500;
    public static final int VERSION_1501 = 1501;
    public static final int VERSION_1502 = 1502;
    public static final int VERSION_1503 = 1503;
    public static final int VERSION_1504 = 1504;
    public static final int VERSION_1505 = 1505;
    public static final int VERSION_1506 = 1506;
    public static final int VERSION_1507 = 1507;
    public static final int VERSION_1508 = 1508;
    public static final int VERSION_1509 = 1509;
    public static final int VERSION_1510 = 1510;
    public static final int VERSION_1511 = 1511;
    public static final int VERSION_1512 = 1512;
    public static final int VERSION_1513 = 1513;
    public static final int VERSION_1514 = 1514;
    public static final int VERSION_1515 = 1515;
    public static final int VERSION_1516 = 1516;
    public static final int VERSION_1517 = 1517;
    public static final int VERSION_1518 = 1518;
    public static final int VERSION_1519 = 1519;
    public static final int VERSION_1520 = 1520;
    public static final int VERSION_1521 = 1521;
    public static final int VERSION_1522 = 1522;
    public static final int VERSION_1523 = 1523;
    public static final int VERSION_1524 = 1524;
    public static final int VERSION_1525 = 1525;
    public static final int VERSION_1526 = 1526;
    public static final int VERSION_1527 = 1527;
    public static final int VERSION_1528 = 1528;
    public static final int VERSION_16003000 = 16003000;
    public static final int VERSION_16003001 = 16003001;
    public static final int VERSION_16003002 = 16003002;
    public static final int VERSION_16003003 = 16003003;
    public static final int VERSION_800 = 800;
    public static final int VERSION_801 = 801;
    public static final int VERSION_802 = 802;
    public static final int VERSION_810 = 810;
    public static final int VERSION_841 = 841;
    public static final int VERSION_842 = 842;
    private static final int WATERMARK_MASTER_RESOURCE = 86;
    private static final int WIDGET_DISPLAY_LIST = 66;
    private static final int WIDGET_DISPLAY_LIST_ID = 67;
    private static final int WIDGET_SET = 64;
    private static final int WIDGET_SET_ID = 65;
    private static String sBulkInsertError = "";
    private a mDatabase;

    /* loaded from: classes9.dex */
    public static final class a extends SQLiteOpenHelper {
        public static final HashMap b = new HashMap();

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList f13972a;

        public a(Context context) {
            super(context, "gallery.db", (SQLiteDatabase.CursorFactory) null, 16003003);
            ArrayList arrayList = new ArrayList();
            this.f13972a = arrayList;
            HashMap hashMap = b;
            hashMap.put("local_media", new twb());
            hashMap.put("recycle_media", new cli());
            rvc rvc = new rvc();
            hashMap.put("memories_set", rvc);
            hashMap.put("memories_setmap", rvc);
            hashMap.put("memories_setmap_view", rvc);
            hashMap.put("append_to_album", new o51());
            hashMap.put("other_album_set", new ble());
            hashMap.put("locked_pictures", new jzb());
            hashMap.put("download_url", new zt5());
            f3o f3o = new f3o();
            hashMap.put("widget_set", f3o);
            hashMap.put("widget_display_list", f3o);
            qfk qfk = new qfk();
            hashMap.put("shared_album", qfk);
            hashMap.put("shared_media", qfk);
            arrayList.add(new rwb(context));
            arrayList.add(new ln5(context));
            arrayList.add(new ao5(context));
        }

        public static eyj a(String str) {
            return (eyj) b.get(str);
        }

        public final void c(int i, @Nullable Bundle bundle) {
            mq.b("sendTableEvent ", i, GalleryProvider.TAG, 5);
            Iterator it = this.f13972a.iterator();
            while (it.hasNext()) {
                yna yna = (yna) it.next();
                if (yna instanceof boa) {
                    ((boa) yna).c(i, bundle);
                }
            }
        }

        public final void k(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            boolean z;
            kg8.K(GalleryProvider.TAG, cfi.a("updateDatabase, from = ", i, ", to = ", i2), null);
            if (i < i2) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new twb());
                arrayList.add(new cli());
                arrayList.add(new rvc());
                arrayList.add(new dej());
                arrayList.add(new fej());
                arrayList.add(new vdj());
                arrayList.add(new rw8());
                arrayList.add(new o51());
                arrayList.add(new uud());
                arrayList.add(new ble());
                arrayList.add(new jzb());
                arrayList.add(new njj());
                arrayList.add(new zt5());
                arrayList.add(new ot7());
                arrayList.add(new efj());
                arrayList.add(new gnk());
                arrayList.add(new zwj());
                arrayList.add(new f3o());
                arrayList.add(new zu7());
                arrayList.add(new qfk());
                arrayList.add(new gej());
                arrayList.add(new i26());
                arrayList.add(new j3f());
                arrayList.add(new gtn());
                arrayList.add(new ih2());
                arrayList.add(new iej());
                arrayList.add(new t5f());
                arrayList.add(new o2f());
                arrayList.add(new wej());
                arrayList.add(new jgh());
                arrayList.add(new ah0());
                arrayList.add(new fgl());
                arrayList.add(new yr3());
                arrayList.add(new zdj());
                arrayList.add(new uw9());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    try {
                        ((rw1) it.next()).d(sQLiteDatabase, i, i2);
                    } catch (Exception e) {
                        kg8.o(GalleryProvider.TAG, "updateDatabase, e: ", e);
                    }
                }
                if (p0d.c.f8301a == 5) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS cloud_media");
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS recycle_media");
                }
            }
            Iterator it2 = this.f13972a.iterator();
            while (it2.hasNext()) {
                ((yna) it2.next()).b(sQLiteDatabase);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
            super.onConfigure(sQLiteDatabase);
            Iterator it = this.f13972a.iterator();
            while (it.hasNext()) {
                ((yna) it.next()).a(sQLiteDatabase);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            kg8.b(GalleryProvider.TAG, 3, "onCreate");
            k(sQLiteDatabase, 0, 16003003);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            kg8.b(GalleryProvider.TAG, 3, "onDowngrade");
            kg8.I(GalleryProvider.TAG, "downDatabase, from = " + i + ", to = " + i2);
            m65.f(sQLiteDatabase);
            k(sQLiteDatabase, 0, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onOpen(SQLiteDatabase sQLiteDatabase) {
            super.onOpen(sQLiteDatabase);
            sQLiteDatabase.enableWriteAheadLogging();
            sQLiteDatabase.execSQL("PRAGMA synchronous = NORMAL");
            kg8.d(GalleryProvider.TAG, "onOpen, is wal = " + sQLiteDatabase.isWriteAheadLoggingEnabled());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            kg8.b(GalleryProvider.TAG, 3, "onUpgrade");
            k(sQLiteDatabase, i, i2);
        }
    }

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        URI_MATCHER = uriMatcher;
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "local_media", 1);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "local_media/#", 2);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "local_media_internal", 3);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "local_media_internal/#", 4);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "recycle_media", 5);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "recycle_media/#", 6);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "cloud_media_internal", 7);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "cloud_media_internal/#", 8);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "memories_set", 9);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "memories_set/#", 10);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "memories_setmap", 11);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "memories_setmap/#", 12);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "memories_setmap_view", 13);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "memories_setmap_view/#", 14);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_face", 15);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_face/#", 16);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_face_backup", 17);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_face_backup/#", 18);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_face_view", 19);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_face_view/#", 20);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_face_group_view", 21);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_face_group_view/#", 22);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_label", 23);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_label/#", 24);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_label_backup", 25);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_label_backup/#", 26);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_abort_file", 27);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_abort_file/#", 28);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "pet", 29);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "pet/#", 30);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "pet_view", 31);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "pet_view/#", 32);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "person_pet_list_view", 33);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "person_pet_list_view/#", 34);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "person_pet_group", 35);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "person_pet_group/#", 36);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "person_pet_group_detail_view", 37);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "person_pet_group_detail_view/#", 38);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "person_pet_group_list_view", 39);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "person_pet_group_list_view/#", 40);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "geo_route", 41);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "geo_route/#", 42);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "append_to_album", 43);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "append_to_album/#", 44);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "ocr_pages_v2", 45);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "ocr_pages_v2/#", 46);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "other_album_set", 47);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "other_album_set/#", 48);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "locked_pictures", 49);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "locked_pictures/#", 50);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "search_history", 51);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "search_history/#", 52);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "download_url", 53);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "download_url/#", 54);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "festival", 55);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "festival/#", 56);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "similar_feature", 57);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "similar_feature/#", 58);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "senior_media", 59);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "senior_media/#", 60);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "raw_query", 61);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scene_crash", 62);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scene_crash/#", 63);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "widget_set", 64);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "widget_set/#", 65);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "widget_display_list", 66);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "widget_display_list/#", 67);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "file_info", 68);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "file_info/#", 69);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "shared_album", 70);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "shared_album/#", 71);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "shared_media", 72);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "shared_media/#", 73);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "shared_invite", 74);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "shared_invite/#", 75);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "cloud_media", 78);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "filter_local_view", 79);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "filter_local_view/#", 80);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_multi_modal", 81);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_multi_modal/#", 82);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "edit_info", 83);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "edit_info/#", 84);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "personal_info_collection", 85);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "watermark_master_resource", 86);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "button_config_resource", 87);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_ocr_embedding", 88);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_ocr_embedding/#", 89);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_travel", 90);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_travel/#", 91);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_travel_view", 92);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_travel_view/#", 93);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "poi_grid_route", 94);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "poi_grid_route/#", 95);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "album_hide_on_time_line_page", 96);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "album_hide_on_time_line_page/#", 97);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_study", 98);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_study/#", 99);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "cloud_sync_abandon_data", 100);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "cloud_sync_abandon_data/#", 101);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_caption", 102);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_caption/#", 103);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_health", 104);
        uriMatcher.addURI("com.oplus.gallery.database.provider.gallery", "scan_health/#", 105);
    }

    private void appendValuesVariableSQL(StringBuilder sb, int i, int i2) {
        for (int i3 = 0; i3 < i; i3++) {
            sb.append("(");
            for (int i4 = 0; i4 < i2; i4++) {
                sb.append("?,");
            }
            sb.deleteCharAt(sb.length() - 1);
            sb.append("),");
        }
        k35.b(sb, -1);
    }

    private boolean applyOperation(ContentProviderResult[] contentProviderResultArr, ContentProviderOperation contentProviderOperation, Uri uri, int i) {
        if (uri.getBooleanQueryParameter("exception-allowed", false)) {
            try {
                contentProviderResultArr[i] = contentProviderOperation.apply(this, contentProviderResultArr, i);
                return true;
            } catch (Exception e) {
                kg8.o(TAG, "applyOperation allowed exception, error:", e);
                contentProviderResultArr[i] = new ContentProviderResult(0);
                return false;
            }
        } else {
            contentProviderResultArr[i] = contentProviderOperation.apply(this, contentProviderResultArr, i);
            return true;
        }
    }

    private int bulkInsertWhenDataAligned(@NonNull SQLiteDatabase sQLiteDatabase, @NonNull String str, @NonNull ContentValues[] contentValuesArr) {
        Object[] array = contentValuesArr[0].keySet().toArray();
        int length = array.length;
        if (length > 0) {
            int length2 = contentValuesArr.length;
            StringBuilder sb = new StringBuilder();
            int i = length2 * length;
            fillBulkInsertHeadSQL(sb, str, array);
            if (i > 999) {
                int length3 = sb.length();
                int i2 = 999 / length;
                appendValuesVariableSQL(sb, i2, length);
                String sb2 = sb.toString();
                Object[] objArr = new Object[i2 * length];
                sQLiteDatabase.beginTransaction();
                int i3 = 0;
                int i4 = i2;
                while (i4 <= length2) {
                    try {
                        fillBindArgs(objArr, array, contentValuesArr, i3, i4);
                        sQLiteDatabase.execSQL(sb2, objArr);
                        i4 += i2;
                        objArr = objArr;
                        i3 = i4;
                    } finally {
                        sQLiteDatabase.endTransaction();
                    }
                }
                if (i3 < length2) {
                    sb.setLength(length3);
                    int i5 = length2 - i3;
                    appendValuesVariableSQL(sb, i5, length);
                    Object[] objArr2 = new Object[i5 * length];
                    fillBindArgs(objArr2, array, contentValuesArr, i3, length2);
                    sQLiteDatabase.execSQL(sb.toString(), objArr2);
                }
                sQLiteDatabase.setTransactionSuccessful();
            } else {
                appendValuesVariableSQL(sb, length2, length);
                Object[] objArr3 = new Object[i];
                fillBindArgs(objArr3, array, contentValuesArr, 0, length2);
                sQLiteDatabase.execSQL(sb.toString(), objArr3);
            }
            return length2;
        }
        throw new IllegalArgumentException(lda.b("bulkInserWhenDataAligned, projections is null or empty. table: ", str));
    }

    private int bulkInsertWhenDataNoAligned(@NonNull Uri uri, @NonNull SQLiteDatabase sQLiteDatabase, @NonNull String str, @NonNull ContentValues[] contentValuesArr) {
        try {
            sQLiteDatabase.beginTransaction();
            int i = 0;
            for (ContentValues contentValues : contentValuesArr) {
                if (!(contentValues == null || insertInternal(uri, str, contentValues, false) == null)) {
                    i++;
                }
            }
            sQLiteDatabase.setTransactionSuccessful();
            return i;
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    private Pair<String, Boolean> checkRawQuerySqlString(String str) {
        boolean z;
        if (!TextUtils.isEmpty(str) && str.contains("local_media") && m65.h.matcher(str).find() && ((Boolean) ps7.l0.getValue()).booleanValue()) {
            is isVar = new is(str);
            lg2 lg2 = new lg2();
            Intrinsics.checkNotNullParameter(lg2, "onMakeSimpleValidator");
            isVar.e = lg2;
            if (isVar.a(0) == isVar.b) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                boolean[] zArr = {false};
                im8 im8 = new BiFunction(zArr) { // from class: com.oplus.aiunit.vision.im8

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ boolean[] f5553a;

                    {
                        this.f5553a = r1;
                    }

                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj, Object obj2) {
                        return GalleryProvider.a(this.f5553a, (is) obj, (String) obj2);
                    }
                };
                Intrinsics.checkNotNullParameter(im8, "newSimpleSqlSupplier");
                String sb = isVar.c.toString();
                Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
                String str2 = (String) im8.apply(isVar, sb);
                Iterator it = isVar.f.iterator();
                while (it.hasNext()) {
                    str2 = ((iw1) it.next()).e(str2);
                }
                return new Pair<>(str2, Boolean.valueOf(zArr[0]));
            }
        }
        return new Pair<>(str, Boolean.FALSE);
    }

    private String[] combine(List<String> list, String[] strArr) {
        int i;
        int size = list.size();
        if (size == 0) {
            return strArr;
        }
        if (strArr != null) {
            i = strArr.length;
        } else {
            i = 0;
        }
        String[] strArr2 = new String[size + i];
        for (int i2 = 0; i2 < size; i2++) {
            strArr2[i2] = list.get(i2);
        }
        for (int i3 = 0; i3 < i; i3++) {
            strArr2[size + i3] = strArr[i3];
        }
        return strArr2;
    }

    private boolean copyTableIfNeed(Uri uri, SQLiteDatabase sQLiteDatabase) {
        String queryParameter = uri.getQueryParameter("copy_table_type");
        if ("backup_scan_face_table".equals(queryParameter)) {
            sQLiteDatabase.execSQL("DELETE FROM scan_face_backup");
            sQLiteDatabase.execSQL("INSERT INTO scan_face_backup SELECT * FROM scan_face");
            return true;
        } else if (!"rollback_scan_face_table".equals(queryParameter)) {
            return false;
        } else {
            sQLiteDatabase.execSQL("DELETE FROM scan_face");
            sQLiteDatabase.execSQL("INSERT INTO scan_face SELECT * FROM scan_face_backup");
            return true;
        }
    }

    private void fillBindArgs(Object[] objArr, Object[] objArr2, ContentValues[] contentValuesArr, int i, int i2) {
        int length = objArr2.length;
        int i3 = 0;
        while (i < i2) {
            ContentValues contentValues = contentValuesArr[i];
            int i4 = 0;
            while (i4 < length) {
                objArr[i3] = contentValues.get((String) objArr2[i4]);
                i4++;
                i3++;
            }
            i++;
        }
    }

    private void fillBulkInsertHeadSQL(StringBuilder sb, String str, Object[] objArr) {
        sb.append("INSERT INTO ");
        sb.append(str);
        sb.append('(');
        for (Object obj : objArr) {
            sb.append(obj);
            sb.append(",");
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append(')');
        sb.append(" VALUES ");
    }

    public static String getBulkInsertError() {
        return sBulkInsertError;
    }

    private String getMatchTable(Uri uri) {
        return getMatchTable(uri, false);
    }

    private String getOperationType(@NonNull ArrayList<ContentProviderOperation> arrayList) {
        if (arrayList.get(0).isInsert()) {
            if (arrayList.size() == 1) {
                return "insert";
            }
            return "insert_m";
        } else if (arrayList.get(0).isDelete()) {
            if (arrayList.size() == 1) {
                return IndexProtocol.METHOD_DELETE;
            }
            return "delete_m";
        } else if (!arrayList.get(0).isUpdate()) {
            return null;
        } else {
            if (arrayList.size() == 1) {
                return IndexProtocol.METHOD_UPDATE;
            }
            return "update_m";
        }
    }

    private boolean hasMatchWhere(Uri uri) {
        switch (URI_MATCHER.match(uri)) {
            case 4:
            case 6:
            case 8:
            case 10:
            case 12:
            case 14:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 28:
            case 42:
            case 44:
            case 46:
            case 48:
            case 50:
            case 52:
            case 54:
            case 56:
            case 63:
            case 71:
            case 73:
            case 75:
            case 80:
            case 84:
            case 95:
            case 97:
            case 103:
                return true;
            default:
                return false;
        }
    }

    private Uri insertInternal(Uri uri, String str, ContentValues contentValues, boolean z) {
        long j;
        SQLiteDatabase writableDatabase = this.mDatabase.getWritableDatabase();
        if (writableDatabase == null) {
            throw new IllegalStateException(lda.b("insertInternal, Couldn't open database for table: ", str));
        } else if (!TextUtils.isEmpty(str)) {
            boolean equals = str.equals("local_media");
            if (z && equals) {
                ContentValues contentValues2 = new ContentValues(contentValues);
                jxb.b(contentValues2);
                contentValues = contentValues2;
            }
            if (!bi8.f2380a || !z) {
                j = 0;
            } else {
                j = System.currentTimeMillis();
            }
            Uri uri2 = null;
            long insert = writableDatabase.insert(str, null, contentValues);
            if (bi8.f2380a && z) {
                StringBuilder sb = new StringBuilder("insertInternal cost: ");
                kg8 kg8 = kg8.f6299a;
                edo.a(j, sb, ", ");
                this.mDatabase.getClass();
                sb.append(g25.d(str, contentValues, a.a(str)));
                sb.append(", rowId: ");
                sb.append(insert);
                kg8.b(TAG, 3, sb.toString());
            }
            if (insert > 0) {
                uri2 = ContentUris.withAppendedId(uri, insert);
                if (z && equals) {
                    awb.a(true);
                }
            }
            return uri2;
        } else {
            throw new IllegalStateException(lda.b("insertInternal, Unknown table: ", str));
        }
    }

    private boolean isDataAligned(@NonNull ContentValues[] contentValuesArr) {
        Set<String> keySet = contentValuesArr[0].keySet();
        for (int i = 1; i < contentValuesArr.length; i++) {
            if (!keySet.equals(contentValuesArr[i].keySet())) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$checkRawQuerySqlString$1(boolean[] zArr, is isVar, String str) {
        if (str == null) {
            return str;
        }
        zArr[0] = true;
        return str.replaceAll("\\blocal_media\\b", "filter_local_view");
    }

    private void logEveryInsertValues(String str, ContentValues[] contentValuesArr) {
        if (contentValuesArr != null) {
            this.mDatabase.getClass();
            eyj a2 = a.a(str);
            int i = 0;
            while (i < contentValuesArr.length && i < ((Number) bi8.b.getValue()).intValue()) {
                kg8.e(TAG, g25.d(str, contentValuesArr[i], a2), null);
                i++;
            }
        }
    }

    private Cursor queryInternal(@NonNull Uri uri, SQLiteDatabase sQLiteDatabase, String str, String[] strArr, Bundle bundle) {
        boolean booleanQueryParameter;
        boolean z;
        Object obj;
        if (!TextUtils.isEmpty(str)) {
            long currentTimeMillis = System.currentTimeMillis();
            String[] stringArray = bundle.getStringArray("android:query-arg-sql-selection-args");
            String string = bundle.getString("android:query-arg-sql-selection");
            String string2 = bundle.getString("android:query-arg-sql-sort-order");
            String string3 = bundle.getString("android:query-arg-sql-group-by");
            String string4 = bundle.getString("android:query-arg-sql-having");
            String string5 = bundle.getString("android:query-arg-sql-limit");
            ArrayList arrayList = new ArrayList();
            SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
            w90.l(uri, sQLiteQueryBuilder);
            sQLiteQueryBuilder.setTables(str);
            if (hasMatchWhere(uri)) {
                sQLiteQueryBuilder.appendWhere("_id=?");
                arrayList.add(uri.getPathSegments().get(1));
            }
            int match = URI_MATCHER.match(uri);
            if (match == 3 || match == 4) {
                boolean z2 = false;
                booleanQueryParameter = uri.getBooleanQueryParameter("ignore-invalid", false);
                if (TextUtils.isEmpty(string) || !string.contains("invalid")) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && !booleanQueryParameter) {
                    Pattern pattern = m65.f7057a;
                    sQLiteQueryBuilder.appendWhereStandalone("(invalid IN (0,4))");
                }
                if (TextUtils.isEmpty(string) || !string.contains("is_trashed")) {
                    z2 = true;
                }
                if (z2) {
                    sQLiteQueryBuilder.appendWhereStandalone(m65.q("local_media"));
                }
            } else {
                booleanQueryParameter = false;
            }
            if ("local_media".equals(str)) {
                Pattern pattern2 = m65.f7057a;
                if (((Boolean) ps7.l0.getValue()).booleanValue()) {
                    sQLiteQueryBuilder.appendWhereStandalone(m65.v(4));
                }
            }
            String[] combine = combine(arrayList, stringArray);
            try {
                Cursor query = sQLiteQueryBuilder.query(sQLiteDatabase, strArr, string, combine, string3, string4, string2, string5);
                if (bi8.f2380a) {
                    StringBuilder sb = new StringBuilder("queryInternal  count: ");
                    if (query == null) {
                        obj = "null";
                    } else {
                        obj = Integer.valueOf(query.getCount());
                    }
                    sb.append(obj);
                    sb.append(", cost: ");
                    kg8 kg8 = kg8.f6299a;
                    edo.a(currentTimeMillis, sb, ", ");
                    this.mDatabase.getClass();
                    sb.append(g25.f(str, strArr, string, combine, string3, string4, string2, string5, a.a(str)));
                    sb.append(", ignoreInvalid: ");
                    sb.append(booleanQueryParameter);
                    kg8.b(TAG, 3, sb.toString());
                }
                return query;
            } catch (Throwable th) {
                if (bi8.f2380a) {
                    StringBuilder sb2 = new StringBuilder("queryInternal  count: null, cost: ");
                    kg8 kg82 = kg8.f6299a;
                    edo.a(currentTimeMillis, sb2, ", ");
                    this.mDatabase.getClass();
                    sb2.append(g25.f(str, strArr, string, combine, string3, string4, string2, string5, a.a(str)));
                    sb2.append(", ignoreInvalid: ");
                    sb2.append(booleanQueryParameter);
                    kg8.b(TAG, 3, sb2.toString());
                }
                throw th;
            }
        } else {
            throw new IllegalStateException(zxh.a("query, Unknown uri: ", uri));
        }
    }

    private Bundle rawExecuteSQL(String str, Object[] objArr) {
        Object[] objArr2;
        if (!TextUtils.isEmpty(str)) {
            SQLiteDatabase writableDatabase = this.mDatabase.getWritableDatabase();
            if (writableDatabase != null) {
                long currentTimeMillis = System.currentTimeMillis();
                if (objArr == null) {
                    try {
                        try {
                            objArr2 = new Object[0];
                        } catch (Exception e) {
                            kg8.o(TAG, "rawExecuteSQL error:", e);
                            if (!bi8.f2380a) {
                                return null;
                            }
                            kg8.d(TAG, String.format("rawExecuteSQL, %s,\n sArgs:%s,\n cost:%s", f87.f(str), f87.f(Arrays.toString(objArr)), yj3.a(currentTimeMillis)));
                            return null;
                        }
                    } finally {
                        if (bi8.f2380a) {
                            String f = f87.f(str);
                            String f2 = f87.f(Arrays.toString(objArr));
                            kg8 kg8 = kg8.f6299a;
                            kg8.d(TAG, String.format("rawExecuteSQL, %s,\n sArgs:%s,\n cost:%s", f, f2, yj3.a(currentTimeMillis)));
                        }
                    }
                } else {
                    objArr2 = objArr;
                }
                writableDatabase.execSQL(str, objArr2);
                return new Bundle();
            }
            throw new IllegalStateException("rawExecuteSQL, Couldn't open database for table");
        }
        throw new IllegalArgumentException("rawExecuteSQL, sql is null or empty");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:44:0x0042 */
    /* JADX DEBUG: Multi-variable search result rejected for r22v0, resolved type: android.database.sqlite.SQLiteDatabase */
    /* JADX DEBUG: Multi-variable search result rejected for r15v1, resolved type: android.util.Pair */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r15v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object[], java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r15v4, types: [android.util.Pair] */
    private Cursor rawQuery(SQLiteDatabase sQLiteDatabase, String str, Bundle bundle, CancellationSignal cancellationSignal) {
        String str2;
        String str3;
        Integer num;
        String str4;
        Integer num2;
        Object[] objArr = bundle;
        long currentTimeMillis = System.currentTimeMillis();
        String string = objArr.getString("gallery3d:query-raw-sql");
        Pair isEmpty = TextUtils.isEmpty(string);
        Cursor cursor = null;
        if (isEmpty != 0) {
            kg8.n(TAG, "rawQuery, rawSql is null, table: " + str);
            return null;
        }
        try {
            objArr = objArr.getStringArray("android:query-arg-sql-selection-args");
            isEmpty = checkRawQuerySqlString(string);
            try {
                Cursor rawQuery = sQLiteDatabase.rawQuery((String) ((Pair) isEmpty).first, objArr, cancellationSignal);
                if (!bi8.f2380a) {
                    return rawQuery;
                }
                StringBuilder sb = new StringBuilder("rawQuery cost: ");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                sb.append(", table: ");
                sb.append(str);
                sb.append(", rawSql: ");
                sb.append(f87.f(string));
                sb.append(", sqlStr: ");
                if (((Boolean) ((Pair) isEmpty).second).booleanValue()) {
                    str4 = f87.f((String) ((Pair) isEmpty).first);
                } else {
                    str4 = "Same as rawSql";
                }
                sb.append(str4);
                sb.append(", sArgs: ");
                sb.append(f87.f(Arrays.toString((Object[]) objArr)));
                sb.append(", count: ");
                if (rawQuery == null) {
                    num2 = "null";
                } else {
                    num2 = Integer.valueOf(rawQuery.getCount());
                }
                sb.append(num2);
                kg8.b(TAG, 3, sb.toString());
                return rawQuery;
            } catch (Exception unused) {
                if (((Boolean) ((Pair) isEmpty).second).booleanValue()) {
                    cursor = sQLiteDatabase.rawQuery(string, objArr, cancellationSignal);
                }
                if (bi8.f2380a) {
                    StringBuilder sb2 = new StringBuilder("rawQuery cost: ");
                    kg8 kg82 = kg8.f6299a;
                    sb2.append(System.currentTimeMillis() - currentTimeMillis);
                    sb2.append(", table: ");
                    sb2.append(str);
                    sb2.append(", rawSql: ");
                    sb2.append(f87.f(string));
                    sb2.append(", sqlStr: ");
                    if (((Boolean) ((Pair) isEmpty).second).booleanValue()) {
                        str3 = f87.f((String) ((Pair) isEmpty).first);
                    } else {
                        str3 = "Same as rawSql";
                    }
                    sb2.append(str3);
                    sb2.append(", sArgs: ");
                    sb2.append(f87.f(Arrays.toString((Object[]) objArr)));
                    sb2.append(", count: ");
                    if (cursor == null) {
                        num = "null";
                    } else {
                        num = Integer.valueOf(cursor.getCount());
                    }
                    sb2.append(num);
                    kg8.b(TAG, 3, sb2.toString());
                }
                return cursor;
            }
        } catch (Throwable th) {
            if (bi8.f2380a) {
                StringBuilder sb3 = new StringBuilder("rawQuery cost: ");
                kg8 kg83 = kg8.f6299a;
                sb3.append(System.currentTimeMillis() - currentTimeMillis);
                sb3.append(", table: ");
                sb3.append(str);
                sb3.append(", rawSql: ");
                sb3.append(f87.f(string));
                sb3.append(", sqlStr: ");
                if (((Boolean) isEmpty.second).booleanValue()) {
                    str2 = f87.f((String) isEmpty.first);
                } else {
                    str2 = "Same as rawSql";
                }
                sb3.append(str2);
                sb3.append(", sArgs: ");
                sb3.append(f87.f(Arrays.toString(objArr)));
                sb3.append(", count: ");
                sb3.append((Object) "null");
                kg8.b(TAG, 3, sb3.toString());
            }
            throw th;
        }
    }

    private static void setsBulkInsertError(String str) {
        sBulkInsertError = str;
    }

    @Override // android.content.ContentProvider
    @NonNull
    public ContentProviderResult[] applyBatch(@NonNull ArrayList<ContentProviderOperation> arrayList) {
        try {
            int size = arrayList.size();
            if (size != 0) {
                getMatchTable(arrayList.get(0).getUri());
                SQLiteDatabase writableDatabase = this.mDatabase.getWritableDatabase();
                if (writableDatabase != null) {
                    getOperationType(arrayList);
                    HashSet hashSet = new HashSet();
                    ContentProviderResult[] contentProviderResultArr = new ContentProviderResult[size];
                    writableDatabase.beginTransaction();
                    for (int i = 0; i < size; i++) {
                        ContentProviderOperation contentProviderOperation = arrayList.get(i);
                        Uri uri = contentProviderOperation.getUri();
                        if (applyOperation(contentProviderResultArr, contentProviderOperation, uri, i)) {
                            hashSet.add(uri);
                        }
                    }
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                    if (getContext() != null) {
                        ContentResolver contentResolver = getContext().getContentResolver();
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            Uri uri2 = (Uri) it.next();
                            u7n u7n = u7n.f10691a;
                            String matchTable = getMatchTable(uri2);
                            u7n.getClass();
                            u7n.c(contentResolver, uri2, null, matchTable);
                        }
                    }
                    return contentProviderResultArr;
                }
                throw new IllegalStateException("applyBatch, Couldn't open database.");
            }
            throw new IllegalStateException("applyBatch, operations is null or empty.");
        } catch (Exception e) {
            kg8.o(TAG, "applyBatch, error: ", e);
            throw e;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:104:0x01fb  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x010f A[Catch: Exception -> 0x0188, all -> 0x017b, TRY_ENTER, TryCatch #14 {Exception -> 0x0188, all -> 0x017b, blocks: (B:51:0x010f, B:52:0x0114), top: B:122:0x010d }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0114 A[Catch: Exception -> 0x0188, all -> 0x017b, TRY_LEAVE, TryCatch #14 {Exception -> 0x0188, all -> 0x017b, blocks: (B:51:0x010f, B:52:0x0114), top: B:122:0x010d }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0148  */
    @Override // android.content.ContentProvider
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int bulkInsert(@androidx.annotation.NonNull android.net.Uri r23, @androidx.annotation.NonNull android.content.ContentValues[] r24) {
        /*
        // Method dump skipped, instructions count: 554
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.database.provider.GalleryProvider.bulkInsert(android.net.Uri, android.content.ContentValues[]):int");
    }

    @Override // android.content.ContentProvider
    @SuppressLint({"ContentProviderCall"})
    public Bundle call(@NonNull String str, @Nullable String str2, @Nullable Bundle bundle) {
        if ("raw-execute".equals(str) && bundle != null) {
            return rawExecuteSQL(bundle.getString("key_sql"), bundle.getStringArray("key_args"));
        }
        if ("notifyAlbumSetSyncEnd".equals(str)) {
            this.mDatabase.c(1, bundle);
            return null;
        }
        if ("notifyAlbumSetFullSyncEnd".equals(str)) {
            this.mDatabase.c(2, bundle);
        }
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:45:0x0113
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:86)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @Override // android.content.ContentProvider
    public int delete(@androidx.annotation.NonNull android.net.Uri r26, java.lang.String r27, java.lang.String[] r28) {
        /*
        // Method dump skipped, instructions count: 575
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.database.provider.GalleryProvider.delete(android.net.Uri, java.lang.String, java.lang.String[]):int");
    }

    @Override // android.content.ContentProvider
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(@NonNull Uri uri, ContentValues contentValues) {
        String matchTable = getMatchTable(uri);
        try {
            Uri insertInternal = insertInternal(uri, matchTable, contentValues, true);
            if (!(insertInternal == null || getContext() == null)) {
                u7n u7n = u7n.f10691a;
                ContentResolver contentResolver = getContext().getContentResolver();
                u7n.getClass();
                u7n.c(contentResolver, insertInternal, null, matchTable);
            }
            return insertInternal;
        } catch (Exception e) {
            kg8.o(TAG, "insert uri: " + uri + ", exception: ", e);
            throw e;
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.mDatabase = new a(getContext());
        kg8.I(TAG, "onCreate");
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return query(uri, strArr, m65.d(str, str2, uri.getQueryParameter("limit"), strArr2), null);
    }

    @Override // android.content.ContentProvider
    public void shutdown() {
        super.shutdown();
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, ContentValues contentValues, String str, String[] strArr) {
        String str2;
        String matchTable = getMatchTable(uri);
        try {
            long currentTimeMillis = System.currentTimeMillis();
            SQLiteDatabase writableDatabase = this.mDatabase.getWritableDatabase();
            if (writableDatabase == null) {
                throw new IllegalStateException("update, Couldn't open database for table: " + matchTable);
            } else if (TextUtils.isEmpty(matchTable)) {
                throw new IllegalStateException("update, Unknown table: " + matchTable);
            } else if (copyTableIfNeed(uri, writableDatabase)) {
                return 0;
            } else {
                if (hasMatchWhere(uri)) {
                    str2 = "_id=" + uri.getPathSegments().get(1);
                } else {
                    str2 = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    if (!TextUtils.isEmpty(str2)) {
                        str2 = str2 + " AND (" + str + ")";
                    } else {
                        str2 = str;
                    }
                }
                if (matchTable.equals("local_media")) {
                    contentValues.put("generation_modified", Long.valueOf(System.currentTimeMillis()));
                    jxb.a(contentValues);
                    String asString = contentValues.getAsString("_data");
                    if (!TextUtils.isEmpty(asString) && TextUtils.isEmpty(contentValues.getAsString(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME))) {
                        contentValues.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, com.oplus.gallery.standard_lib.file.utils.a.h(asString));
                    }
                }
                int update = writableDatabase.update(matchTable, contentValues, str2, strArr);
                if (bi8.f2380a) {
                    StringBuilder sb = new StringBuilder("update cost: ");
                    kg8 kg8 = kg8.f6299a;
                    sb.append(System.currentTimeMillis() - currentTimeMillis);
                    sb.append(", ");
                    this.mDatabase.getClass();
                    sb.append(g25.g(matchTable, contentValues, str, strArr, a.a(matchTable)));
                    sb.append(", count: ");
                    sb.append(update);
                    kg8.b(TAG, 3, sb.toString());
                }
                if (update > 0 && !writableDatabase.inTransaction() && getContext() != null) {
                    u7n u7n = u7n.f10691a;
                    ContentResolver contentResolver = getContext().getContentResolver();
                    u7n.getClass();
                    u7n.c(contentResolver, uri, contentValues, matchTable);
                }
                return update;
            }
        } catch (Exception e) {
            kg8.o(TAG, "update, error: ", e);
            throw e;
        }
    }

    private String getMatchTable(Uri uri, boolean z) {
        int match = URI_MATCHER.match(uri);
        switch (match) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 7:
            case 8:
                return "local_media";
            case 5:
            case 6:
                return "recycle_media";
            case 9:
            case 10:
                return "memories_set";
            case 11:
            case 12:
                return "memories_setmap";
            case 13:
            case 14:
            case 19:
            case 20:
            case 21:
            case 22:
            case 61:
            case 76:
            case 77:
            case 79:
            case 80:
            default:
                if (!z) {
                    return null;
                }
                if (match == 13 || match == 14) {
                    return "memories_setmap_view";
                }
                if (match == 79 || match == 80) {
                    return "filter_local_view";
                }
                switch (match) {
                    case 19:
                    case 20:
                        return "scan_face_view";
                    case 21:
                    case 22:
                        return "scan_face_group_view";
                    default:
                        return null;
                }
            case 15:
            case 16:
                return "scan_face";
            case 17:
            case 18:
                return "scan_face_backup";
            case 23:
            case 24:
                return "scan_label";
            case 25:
            case 26:
                return "scan_label_backup";
            case 27:
            case 28:
                return "scan_abort_file";
            case 29:
            case 30:
                return "pet";
            case 31:
            case 32:
                return "pet_view";
            case 33:
            case 34:
                return "person_pet_list_view";
            case 35:
            case 36:
                return "person_pet_group";
            case 37:
            case 38:
                return "person_pet_group_detail_view";
            case 39:
            case 40:
                return "person_pet_group_list_view";
            case 41:
            case 42:
                return "geo_route";
            case 43:
            case 44:
                return "append_to_album";
            case 45:
            case 46:
                return "ocr_pages_v2";
            case 47:
            case 48:
                return "other_album_set";
            case 49:
            case 50:
                return "locked_pictures";
            case 51:
            case 52:
                return "search_history";
            case 53:
            case 54:
                return "download_url";
            case 55:
            case 56:
                return "festival";
            case 57:
            case 58:
                return "similar_feature";
            case 59:
            case 60:
                return "senior_media";
            case 62:
            case 63:
                return "scene_crash";
            case 64:
            case 65:
                return "widget_set";
            case 66:
            case 67:
                return "widget_display_list";
            case 68:
            case 69:
                return "file_info";
            case 70:
            case 71:
                return "shared_album";
            case 72:
            case 73:
                return "shared_media";
            case 74:
            case 75:
                return "shared_invite";
            case 78:
                return "cloud_media";
            case 81:
            case 82:
                return "scan_multi_modal";
            case 83:
            case 84:
                return "edit_info";
            case 85:
                return "personal_info_collection";
            case 86:
                return "watermark_master_resource";
            case 87:
                return "button_config_resource";
            case 88:
            case 89:
                return "scan_ocr_embedding";
            case 90:
            case 91:
                return "scan_travel";
            case 92:
            case 93:
                return "scan_travel_view";
            case 94:
            case 95:
                return "poi_grid_route";
            case 96:
            case 97:
                return "album_hide_on_time_line_page";
            case 98:
            case 99:
                return "scan_study";
            case 100:
            case 101:
                return "cloud_sync_abandon_data";
            case 102:
            case 103:
                return "scan_caption";
            case 104:
            case 105:
                return "scan_health";
        }
    }

    @Override // android.content.ContentProvider
    public Cursor query(@NonNull Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        String matchTable = getMatchTable(uri, true);
        try {
            SQLiteDatabase readableDatabase = this.mDatabase.getReadableDatabase();
            if (readableDatabase != null) {
                if (bundle == null) {
                    bundle = Bundle.EMPTY;
                }
                if (URI_MATCHER.match(uri) == 61) {
                    return rawQuery(readableDatabase, "raw_query", bundle, cancellationSignal);
                }
                return queryInternal(uri, readableDatabase, matchTable, strArr, bundle);
            }
            throw new IllegalStateException("query, Couldn't open database for table: " + matchTable);
        } catch (Exception e) {
            kg8.o(TAG, "query, uri: " + uri + ", error: ", e);
            throw e;
        }
    }
}
