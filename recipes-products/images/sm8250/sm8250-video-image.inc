IMAGE_INSTALL += "media"

copy_edge_video_rpm() {
    cp ${DEPLOY_DIR_RPM}/aarch64/media-0.1-r0.aarch64.rpm ${IMAGE_ROOTFS}/packages/aarch64/
}

ROOTFS_POSTPROCESS_COMMAND += "copy_edge_video_rpm;"
