package com.dongyoung.mes.file;

import com.google.cloud.storage.Blob;
import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SimpleGcsFileService {

    // GCP 저장소 및 DB 메타 저장 처리 위임(파일처리)

    private final Storage storage;

    @Value("${GCP_STORAGE_BUCKET_NAME}")
    private String BUCKET_NAME;

    /**
     * 파일 업로드 → GCS 경로 반환
     */
    @Transactional
    public String uploadFile(MultipartFile file, String gcsPrefix) throws IOException {
        String objectName = gcsPrefix + UUID.randomUUID() + "_" + file.getOriginalFilename();

        BlobId blobId = BlobId.of(BUCKET_NAME, objectName);
        BlobInfo blobInfo = BlobInfo.newBuilder(blobId)
                .setContentType(file.getContentType())
                .build();

        storage.create(blobInfo, file.getBytes());
        return objectName; // DB에 이 경로 저장
    }


    /**
     * 파일 다운로드
     */
    @Transactional
    public byte[] downloadFile(String gcsPath) {
        Blob blob = storage.get(BlobId.of(BUCKET_NAME, gcsPath));
        if (blob == null) throw new RuntimeException("GCS에 파일이 존재하지 않습니다.");
        return blob.getContent();
    }

    /**
     * 파일 삭제
     */
    @Transactional
    public void deleteFile(String gcsPath) {
        BlobId blobId = BlobId.of(BUCKET_NAME, gcsPath);
        boolean deleted = storage.delete(blobId);
        if (!deleted) throw new RuntimeException("GCS 파일 삭제 실패");
    }


    /**
     * 파일 복제
     */
    public void copyFile(String srcPath, String destPath) {
        BlobId sourceBlobId = BlobId.of(BUCKET_NAME, srcPath);
        BlobId targetBlobId = BlobId.of(BUCKET_NAME, destPath);

        storage.copy(Storage.CopyRequest.of(sourceBlobId, targetBlobId));
    }

}
