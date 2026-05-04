FILESEXTRAPATHS:prepend := "${THISDIR}:"

SRC_URI:append = " file://server-deps.cfg"

YPI_ROOTFS_PARTUUID ?= ""

do_configure:prepend() {
    [ -n "${YPI_ROOTFS_PARTUUID}" ] || return
    sed -i "s/root=PARTUUID=[^ \"]*/root=PARTUUID=${YPI_ROOTFS_PARTUUID}/" \
        ${S}/arch/arm64/boot/dts/rockchip/rk3588-linux.dtsi
}
