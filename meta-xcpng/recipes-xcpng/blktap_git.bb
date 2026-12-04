inherit xcp-ng-rpm

SRCREV = "3c1807b3cbcd108b165202b42e0416042a7468c0"
RPM_BRANCH = "v3.55.5-9.0"

DEPENDS += "xen kernel"

RDEPENDS = "xen"

EXTRA_UPSTREAM_DEPENDS = " \
${ALMA_EPEL_MIRROR}/10.1/x86_64_v2/Packages/lcov-2.0-5.el10_1.alma_altarch.noarch.rpm \
"
