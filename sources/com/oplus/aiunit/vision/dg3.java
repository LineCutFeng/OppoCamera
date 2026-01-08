package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import java.util.ArrayList;
import java.util.List;

/* compiled from: CloudIOFileRoomDao.java */
@Dao
/* loaded from: classes6.dex */
public interface dg3 {
    @Insert(onConflict = 1)
    long A(CloudIOFile cloudIOFile);

    @Query("UPDATE cloudIOFile SET io_url=:setIoUrl, file_size=:setSize WHERE module=:module AND zone=:zone AND type=:type AND file_path=:filePath AND md5=:md5 AND cloud_id =:cloudId AND thumb_info=:thumbInfo AND share_info=:shareInfo")
    @Transaction
    int B(String str, long j, String str2, String str3, int i, String str4, String str5, String str6, String str7, String str8);

    @Query("select * from CloudIOFile where module=:module and zone=:zone and type=:type and file_uri=:fileUri and md5=:md5 and share_info=:shareInfo")
    @Transaction
    ArrayList C(int i, String str, String str2, String str3, String str4, String str5);

    @Query("DELETE from cloudIOFile WHERE module=:module and zone=:zone")
    @Transaction
    int D(String str, String str2);

    @Query("UPDATE cloudIOFile SET space_id=:spaceId, cloud_id=:cloudId, check_payload=:checkPayload, io_url=:ioUrl, complete_url=:completeUrl WHERE module=:module AND zone=:zone AND type=:type AND file_uri=:fileUri AND md5=:md5 AND share_info=:shareInfo")
    @Transaction
    int E(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10);

    @Query("select count(*) from CloudIOFile")
    @Transaction
    int a();

    @Query("DELETE from cloudIOFile")
    @Transaction
    int b();

    @Query("UPDATE cloudIOFile SET space_id=:setEmptySpaceId WHERE space_id in (:spaceIds)")
    @Transaction
    int c(List list);

    @Query("UPDATE cloudIOFile SET slice_rule_id=:setSliceRuleId WHERE module=:module AND zone=:zone AND type=:type AND file_uri=:fileUri AND md5=:md5 AND share_info=:shareInfo")
    @Transaction
    int d(int i, String str, String str2, String str3, String str4, String str5, String str6);

    @Query("UPDATE cloudIOFile SET cloud_id=:setCloudId, check_payload=:setCheckPayload WHERE module=:module AND zone=:zone AND type=:type AND file_uri=:fileUri AND md5=:md5 AND share_info=:shareInfo")
    @Transaction
    int e(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7);

    @Query("select * from CloudIOFile where status !=:successStatus and type=:uploadType and space_id !=:emptySpaceId")
    @Transaction
    ArrayList f(int i, int i2);

    @Query("DELETE from cloudIOFile WHERE module=:module AND zone=:zone AND type=:type AND file_path=:filePath AND md5=:md5 AND cloud_id =:cloudId AND thumb_info=:thumbInfo AND share_info=:shareInfo")
    @Transaction
    int g(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7);

    @Query("UPDATE cloudIOFile SET status=:status, error_code=:setErrorCode, sub_error_code=:setSubErrorCode, error_msg=:setErrorMsg, update_time=:setUpdateTime  WHERE module=:module AND zone=:zone AND type=:type AND file_uri=:fileUri AND md5=:md5 AND share_info=:shareInfo")
    @Transaction
    int h(int i, int i2, int i3, String str, long j, String str2, String str3, int i4, String str4, String str5, String str6);

    @Query("UPDATE cloudIOFile SET status=:status, error_code=:setErrorCode, sub_error_code=:setSubErrorCode, error_msg=:setErrorMsg, update_time=:setUpdateTime WHERE module=:module AND zone=:zone AND type=:type AND file_path=:filePath AND md5=:md5 AND cloud_id =:cloudId AND thumb_info=:thumbInfo AND share_info=:shareInfo")
    @Transaction
    int i(int i, int i2, int i3, String str, long j, String str2, String str3, int i4, String str4, String str5, String str6, String str7, String str8);

    @Query("UPDATE cloudIOFile SET slice_rule_id=:setSliceRuleId WHERE module=:module AND zone=:zone  AND type=:type AND file_path=:filePath AND md5=:md5 AND cloud_id =:cloudId AND thumb_info=:thumbInfo AND share_info=:shareInfo")
    @Transaction
    int j(String str, String str2, String str3, int i, String str4, String str5, String str6, String str7, String str8);

    @Query("select * from CloudIOFile where module=:module and status !=:successStatus and type=:uploadType and space_id !=:emptySpaceId")
    @Transaction
    ArrayList k(int i, int i2, String str);

    @Query("UPDATE cloudIOFile SET status=:status, error_code=:setErrorCode, sub_error_code=:setSubErrorCode, error_msg=:setErrorMsg, update_time=:setUpdateTime, priority=:setPriority, extra=:setExtra, record_id=:setRecordId, space_id=:setSpaceId, limit_type=:setLimitType, ignore_space_logic=:setIgnoreSpaceLogic WHERE module=:module AND zone=:zone AND type=:type AND file_uri=:fileUri AND md5=:md5 AND share_info=:shareInfo")
    @Transaction
    int l(int i, int i2, int i3, String str, long j, int i4, String str2, String str3, String str4, int i5, int i6, String str5, String str6, int i7, String str7, String str8, String str9);

    @Query("UPDATE cloudIOFile SET io_url=:ioUrl, complete_url=:completeUrl WHERE module=:module AND zone=:zone AND type=:type AND file_uri=:fileUri AND md5=:md5 AND share_info=:shareInfo")
    @Transaction
    int m(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7);

    @Query("select * from CloudIOFile where module=:module and zone=:zone and status !=:successStatus and type=:uploadType and space_id !=:emptySpaceId")
    @Transaction
    ArrayList n(int i, int i2, String str, String str2);

    @Query("SELECT * FROM CloudIOFile WHERE module =:module limit :limitSize")
    @Transaction
    ArrayList o(int i, String str);

    @Query("DELETE from cloudIOFile WHERE module=:module AND zone=:zone  AND type=:type AND file_uri=:fileUri AND md5=:md5 AND share_info=:shareInfo")
    @Transaction
    int p(int i, String str, String str2, String str3, String str4, String str5);

    @Query("select * from CloudIOFile where module=:module and zone=:zone")
    @Transaction
    ArrayList q(String str, String str2);

    @Query("UPDATE cloudIOFile SET status=:status, error_code=:setErrorCode, sub_error_code=:setSubErrorCode, error_msg=:setErrorMsg, update_time=:setUpdateTime, priority=:setPriority, extra=:setExtra, record_id=:setRecordId, limit_type=:setLimitType, file_size=:setFileSize WHERE module=:module AND zone=:zone AND type=:type AND file_path=:filePath AND md5=:md5 AND cloud_id =:cloudId AND thumb_info=:thumbInfo AND share_info=:shareInfo")
    @Transaction
    int r(int i, int i2, int i3, String str, long j, int i4, String str2, String str3, int i5, long j2, String str4, String str5, int i6, String str6, String str7, String str8, String str9, String str10);

    @Query("UPDATE cloudIOFile SET space_id=:setSpaceId WHERE module=:module AND zone=:zone AND type=:type AND file_uri=:fileUri AND md5=:md5 AND share_info=:shareInfo")
    @Transaction
    int s(int i, String str, String str2, String str3, String str4, String str5, String str6);

    @Query("select * from CloudIOFile where module=:module")
    @Transaction
    ArrayList t(String str);

    @Query("UPDATE cloudIOFile SET file_size=:setSize WHERE module=:module AND zone=:zone  AND type=:type AND file_uri=:fileUri AND md5=:md5 AND share_info=:shareInfo")
    @Transaction
    int u(long j, String str, String str2, int i, String str3, String str4, String str5);

    @Query("UPDATE cloudIOFile SET status=:status, error_code=:setErrorCode, sub_error_code=:setSubErrorCode, error_msg=:setErrorMsg, update_time=:setUpdateTime, priority=:setPriority, extra=:setExtra, record_id=:setRecordId, limit_type=:setLimitType WHERE module=:module AND zone=:zone AND type=:type AND file_path=:filePath AND md5=:md5 AND cloud_id =:cloudId AND thumb_info=:thumbInfo AND share_info=:shareInfo")
    @Transaction
    int v(int i, int i2, int i3, String str, long j, int i4, String str2, String str3, int i5, String str4, String str5, int i6, String str6, String str7, String str8, String str9, String str10);

    @Query("SELECT * FROM CloudIOFile WHERE update_time < :ts")
    @Transaction
    ArrayList w(long j);

    @Query("UPDATE cloudIOFile SET cache_uri=:setCacheUri WHERE module=:module AND zone=:zone  AND type=:type AND file_path=:filePath AND md5=:md5 AND cloud_id =:cloudId AND thumb_info=:thumbInfo AND share_info=:shareInfo")
    @Transaction
    int x(String str, String str2, String str3, int i, String str4, String str5, String str6, String str7, String str8);

    @Query("select * from CloudIOFile where module=:module and zone=:zone and type=:type and file_path=:filePath and md5=:md5 and cloud_id=:cloudId and thumb_info=:thumbInfo and share_info=:shareInfo")
    @Transaction
    ArrayList y(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7);

    @Query("DELETE from cloudIOFile WHERE module=:module")
    @Transaction
    int z(String str);
}
