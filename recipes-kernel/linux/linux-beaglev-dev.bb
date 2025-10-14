require linux-mainline-common.inc
KERNEL_FEATURES_RISCV = ""

SUMMARY = "Beagle-V Ahead dev kernel recipe"

LIC_FILES_CHKSUM = "file://COPYING;md5=6bc538ed5bd9a7fc9398086aedcd7e46"
KERNEL_VERSION_SANITY_SKIP = "1"

# Downstream patches are taken from Beagle's Kernel fork: https://openbeagle.org/beaglev-ahead/linux
# Network stability is not good enough for Bitbake fetch+checkout
SRCREV_kernel = "4afb9d6bd4c4b3dad7e2c9c48b6c8a55275d8f46"

BRANCH_kernel = "linux-6.15.y"
LINUX_VERSION ?= "6.15.11"

SRC_URI = " \
    git://git.kernel.org/pub/scm/linux/kernel/git/stable/linux.git;protocol=https;branch=${BRANCH_kernel};name=kernel \
    file://0001-dt-binding-riscv-add-T-HEAD-CPU-reset.patch \
    file://0002-th1520-add-cpu-reset-node.patch \
    file://0003-dt-bindings-reset-Add-T-HEAD-TH1520-SoC-Reset-Contro.patch \
    file://0004-reset-thead-Add-TH1520-reset-controller-driver.patch \
    file://0005-dt-bindings-usb-Add-T-HEAD-TH1520-USB-controller.patch \
    file://0006-usb-dwc3-add-T-HEAD-TH1520-usb-driver.patch \
    file://0007-riscv-dts-thead-Add-TH1520-USB-nodes.patch \
    file://0008-riscv-dts-enable-USB-on-beaglev.patch \
    file://0009-riscv-dts-th1520-beaglev-ahead-set-default-triggers-.patch \
    file://0010-riscv-dts-merge-in-openbeagle-dts-changes.patch \
    file://defconfig \
    file://extlinux.conf \
   "

COMPATIBLE_MACHINE = "(beaglev-ahead)"

DEPENDS += "e2fsprogs-native"

