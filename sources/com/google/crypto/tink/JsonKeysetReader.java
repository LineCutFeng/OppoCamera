package com.google.crypto.tink;

import com.google.crypto.tink.proto.EncryptedKeyset;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.proto.KeysetInfo;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.subtle.Base64;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.file.Path;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class JsonKeysetReader implements KeysetReader {
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private final boolean closeStreamAfterReading;
    private final InputStream inputStream;
    private final JSONObject json;
    private boolean urlSafeBase64;

    private JsonKeysetReader(InputStream inputStream, boolean z) {
        this.urlSafeBase64 = false;
        this.inputStream = inputStream;
        this.closeStreamAfterReading = z;
        this.json = null;
    }

    private EncryptedKeyset encryptedKeysetFromJson(JSONObject jSONObject) {
        byte[] bArr;
        validateEncryptedKeyset(jSONObject);
        if (this.urlSafeBase64) {
            bArr = Base64.urlSafeDecode(jSONObject.getString("encryptedKeyset"));
        } else {
            bArr = Base64.decode(jSONObject.getString("encryptedKeyset"));
        }
        return EncryptedKeyset.newBuilder().setEncryptedKeyset(ByteString.copyFrom(bArr)).setKeysetInfo(keysetInfoFromJson(jSONObject.getJSONObject("keysetInfo"))).build();
    }

    private static KeyData.KeyMaterialType getKeyMaterialType(String str) {
        if (str.equals("SYMMETRIC")) {
            return KeyData.KeyMaterialType.SYMMETRIC;
        }
        if (str.equals("ASYMMETRIC_PRIVATE")) {
            return KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE;
        }
        if (str.equals("ASYMMETRIC_PUBLIC")) {
            return KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC;
        }
        if (str.equals("REMOTE")) {
            return KeyData.KeyMaterialType.REMOTE;
        }
        throw new JSONException("unknown key material type: ".concat(str));
    }

    private static OutputPrefixType getOutputPrefixType(String str) {
        if (str.equals("TINK")) {
            return OutputPrefixType.TINK;
        }
        if (str.equals("RAW")) {
            return OutputPrefixType.RAW;
        }
        if (str.equals("LEGACY")) {
            return OutputPrefixType.LEGACY;
        }
        if (str.equals("CRUNCHY")) {
            return OutputPrefixType.CRUNCHY;
        }
        throw new JSONException("unknown output prefix type: ".concat(str));
    }

    private static KeyStatusType getStatus(String str) {
        if (str.equals("ENABLED")) {
            return KeyStatusType.ENABLED;
        }
        if (str.equals("DISABLED")) {
            return KeyStatusType.DISABLED;
        }
        throw new JSONException("unknown status: ".concat(str));
    }

    private KeyData keyDataFromJson(JSONObject jSONObject) {
        byte[] bArr;
        validateKeyData(jSONObject);
        if (this.urlSafeBase64) {
            bArr = Base64.urlSafeDecode(jSONObject.getString("value"));
        } else {
            bArr = Base64.decode(jSONObject.getString("value"));
        }
        return KeyData.newBuilder().setTypeUrl(jSONObject.getString("typeUrl")).setValue(ByteString.copyFrom(bArr)).setKeyMaterialType(getKeyMaterialType(jSONObject.getString("keyMaterialType"))).build();
    }

    private Keyset.Key keyFromJson(JSONObject jSONObject) {
        validateKey(jSONObject);
        return Keyset.Key.newBuilder().setStatus(getStatus(jSONObject.getString("status"))).setKeyId(jSONObject.getInt("keyId")).setOutputPrefixType(getOutputPrefixType(jSONObject.getString("outputPrefixType"))).setKeyData(keyDataFromJson(jSONObject.getJSONObject("keyData"))).build();
    }

    private static KeysetInfo.KeyInfo keyInfoFromJson(JSONObject jSONObject) {
        return KeysetInfo.KeyInfo.newBuilder().setStatus(getStatus(jSONObject.getString("status"))).setKeyId(jSONObject.getInt("keyId")).setOutputPrefixType(getOutputPrefixType(jSONObject.getString("outputPrefixType"))).setTypeUrl(jSONObject.getString("typeUrl")).build();
    }

    private Keyset keysetFromJson(JSONObject jSONObject) {
        validateKeyset(jSONObject);
        Keyset.Builder newBuilder = Keyset.newBuilder();
        if (jSONObject.has("primaryKeyId")) {
            newBuilder.setPrimaryKeyId(jSONObject.getInt("primaryKeyId"));
        }
        JSONArray jSONArray = jSONObject.getJSONArray("key");
        for (int i = 0; i < jSONArray.length(); i++) {
            newBuilder.addKey(keyFromJson(jSONArray.getJSONObject(i)));
        }
        return newBuilder.build();
    }

    private static KeysetInfo keysetInfoFromJson(JSONObject jSONObject) {
        KeysetInfo.Builder newBuilder = KeysetInfo.newBuilder();
        if (jSONObject.has("primaryKeyId")) {
            newBuilder.setPrimaryKeyId(jSONObject.getInt("primaryKeyId"));
        }
        if (jSONObject.has("keyInfo")) {
            JSONArray jSONArray = jSONObject.getJSONArray("keyInfo");
            for (int i = 0; i < jSONArray.length(); i++) {
                newBuilder.addKeyInfo(keyInfoFromJson(jSONArray.getJSONObject(i)));
            }
        }
        return newBuilder.build();
    }

    private static void validateEncryptedKeyset(JSONObject jSONObject) {
        if (!jSONObject.has("encryptedKeyset")) {
            throw new JSONException("invalid encrypted keyset");
        }
    }

    private static void validateKey(JSONObject jSONObject) {
        if (!jSONObject.has("keyData") || !jSONObject.has("status") || !jSONObject.has("keyId") || !jSONObject.has("outputPrefixType")) {
            throw new JSONException("invalid key");
        }
    }

    private static void validateKeyData(JSONObject jSONObject) {
        if (!jSONObject.has("typeUrl") || !jSONObject.has("value") || !jSONObject.has("keyMaterialType")) {
            throw new JSONException("invalid keyData");
        }
    }

    private static void validateKeyset(JSONObject jSONObject) {
        if (!jSONObject.has("key") || jSONObject.getJSONArray("key").length() == 0) {
            throw new JSONException("invalid keyset");
        }
    }

    public static JsonKeysetReader withBytes(byte[] bArr) {
        return new JsonKeysetReader(new ByteArrayInputStream(bArr), true);
    }

    public static JsonKeysetReader withFile(File file) {
        return new JsonKeysetReader(new FileInputStream(file), true);
    }

    public static KeysetReader withInputStream(InputStream inputStream) {
        return new JsonKeysetReader(inputStream, false);
    }

    public static JsonKeysetReader withJsonObject(JSONObject jSONObject) {
        return new JsonKeysetReader(jSONObject);
    }

    public static JsonKeysetReader withPath(String str) {
        return withFile(new File(str));
    }

    public static JsonKeysetReader withString(String str) {
        return new JsonKeysetReader(new ByteArrayInputStream(str.getBytes(UTF_8)), true);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Try blocks wrapping queue limit reached! Please report as an issue!
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:88)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:452)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:51)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @Override // com.google.crypto.tink.KeysetReader
    public com.google.crypto.tink.proto.Keyset read() {
        /*
            r4 = this;
            org.json.JSONObject r0 = r4.json     // Catch: JSONException -> 0x0038, all -> 0x0036
            if (r0 == 0) goto L_0x0014
            com.google.crypto.tink.proto.Keyset r0 = r4.keysetFromJson(r0)     // Catch: JSONException -> 0x0038, all -> 0x0036
            java.io.InputStream r1 = r4.inputStream
            if (r1 == 0) goto L_0x0013
            boolean r4 = r4.closeStreamAfterReading
            if (r4 == 0) goto L_0x0013
            r1.close()
        L_0x0013:
            return r0
        L_0x0014:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: JSONException -> 0x0038, all -> 0x0036
            java.lang.String r1 = new java.lang.String     // Catch: JSONException -> 0x0038, all -> 0x0036
            java.io.InputStream r2 = r4.inputStream     // Catch: JSONException -> 0x0038, all -> 0x0036
            byte[] r2 = com.google.crypto.tink.Util.readAll(r2)     // Catch: JSONException -> 0x0038, all -> 0x0036
            java.nio.charset.Charset r3 = com.google.crypto.tink.JsonKeysetReader.UTF_8     // Catch: JSONException -> 0x0038, all -> 0x0036
            r1.<init>(r2, r3)     // Catch: JSONException -> 0x0038, all -> 0x0036
            r0.<init>(r1)     // Catch: JSONException -> 0x0038, all -> 0x0036
            com.google.crypto.tink.proto.Keyset r0 = r4.keysetFromJson(r0)     // Catch: JSONException -> 0x0038, all -> 0x0036
            java.io.InputStream r1 = r4.inputStream
            if (r1 == 0) goto L_0x0035
            boolean r4 = r4.closeStreamAfterReading
            if (r4 == 0) goto L_0x0035
            r1.close()
        L_0x0035:
            return r0
        L_0x0036:
            r0 = move-exception
            goto L_0x003f
        L_0x0038:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException     // Catch: all -> 0x0036
            r1.<init>(r0)     // Catch: all -> 0x0036
            throw r1     // Catch: all -> 0x0036
        L_0x003f:
            java.io.InputStream r1 = r4.inputStream
            if (r1 == 0) goto L_0x004a
            boolean r4 = r4.closeStreamAfterReading
            if (r4 == 0) goto L_0x004a
            r1.close()
        L_0x004a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.JsonKeysetReader.read():com.google.crypto.tink.proto.Keyset");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Try blocks wrapping queue limit reached! Please report as an issue!
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:88)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:452)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:51)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @Override // com.google.crypto.tink.KeysetReader
    public com.google.crypto.tink.proto.EncryptedKeyset readEncrypted() {
        /*
            r4 = this;
            org.json.JSONObject r0 = r4.json     // Catch: JSONException -> 0x0038, all -> 0x0036
            if (r0 == 0) goto L_0x0014
            com.google.crypto.tink.proto.EncryptedKeyset r0 = r4.encryptedKeysetFromJson(r0)     // Catch: JSONException -> 0x0038, all -> 0x0036
            java.io.InputStream r1 = r4.inputStream
            if (r1 == 0) goto L_0x0013
            boolean r4 = r4.closeStreamAfterReading
            if (r4 == 0) goto L_0x0013
            r1.close()
        L_0x0013:
            return r0
        L_0x0014:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: JSONException -> 0x0038, all -> 0x0036
            java.lang.String r1 = new java.lang.String     // Catch: JSONException -> 0x0038, all -> 0x0036
            java.io.InputStream r2 = r4.inputStream     // Catch: JSONException -> 0x0038, all -> 0x0036
            byte[] r2 = com.google.crypto.tink.Util.readAll(r2)     // Catch: JSONException -> 0x0038, all -> 0x0036
            java.nio.charset.Charset r3 = com.google.crypto.tink.JsonKeysetReader.UTF_8     // Catch: JSONException -> 0x0038, all -> 0x0036
            r1.<init>(r2, r3)     // Catch: JSONException -> 0x0038, all -> 0x0036
            r0.<init>(r1)     // Catch: JSONException -> 0x0038, all -> 0x0036
            com.google.crypto.tink.proto.EncryptedKeyset r0 = r4.encryptedKeysetFromJson(r0)     // Catch: JSONException -> 0x0038, all -> 0x0036
            java.io.InputStream r1 = r4.inputStream
            if (r1 == 0) goto L_0x0035
            boolean r4 = r4.closeStreamAfterReading
            if (r4 == 0) goto L_0x0035
            r1.close()
        L_0x0035:
            return r0
        L_0x0036:
            r0 = move-exception
            goto L_0x003f
        L_0x0038:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException     // Catch: all -> 0x0036
            r1.<init>(r0)     // Catch: all -> 0x0036
            throw r1     // Catch: all -> 0x0036
        L_0x003f:
            java.io.InputStream r1 = r4.inputStream
            if (r1 == 0) goto L_0x004a
            boolean r4 = r4.closeStreamAfterReading
            if (r4 == 0) goto L_0x004a
            r1.close()
        L_0x004a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.JsonKeysetReader.readEncrypted():com.google.crypto.tink.proto.EncryptedKeyset");
    }

    public JsonKeysetReader withUrlSafeBase64() {
        this.urlSafeBase64 = true;
        return this;
    }

    public static JsonKeysetReader withPath(Path path) {
        return withFile(path.toFile());
    }

    private JsonKeysetReader(JSONObject jSONObject) {
        this.urlSafeBase64 = false;
        this.json = jSONObject;
        this.inputStream = null;
        this.closeStreamAfterReading = false;
    }
}
