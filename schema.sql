CREATE TABLE `ylrc_bead_house` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `address` varchar(64) DEFAULT NULL,
  `mobile` varchar(32) DEFAULT NULL,
  `personal_num` int(11) DEFAULT NULL,
  `photo` varchar(64) DEFAULT NULL,
  `remark` varchar(255) DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  `title` varchar(64) DEFAULT NULL,
  `type` varchar(5) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_building` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `address` varchar(64) DEFAULT NULL,
  `build_number` int(11) DEFAULT NULL,
  `name` varchar(64) DEFAULT NULL,
  `remark` varchar(255) DEFAULT NULL,
  `room_number` int(11) DEFAULT NULL,
  `bead_house_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKebqbvvfm9rlm0u023aft29lua` (`bead_house_id`),
  CONSTRAINT `FKebqbvvfm9rlm0u023aft29lua` FOREIGN KEY (`bead_house_id`) REFERENCES `ylrc_bead_house` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_check_in` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `days` int(11) DEFAULT NULL,
  `remark` varchar(255) DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  `total_cost` decimal(19,2) DEFAULT NULL,
  `building_id` bigint(20) DEFAULT NULL,
  `cost_scheme_id` bigint(20) DEFAULT NULL,
  `nurse_work_id` bigint(20) DEFAULT NULL,
  `old_people_id` bigint(20) DEFAULT NULL,
  `room_id` bigint(20) DEFAULT NULL,
  `end_date` datetime DEFAULT NULL,
  `start_date` datetime DEFAULT NULL,
  `bead_house_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK6uss5hf0mm65ml7gtxr1w6ooq` (`building_id`),
  KEY `FK7gwul6lpa4r3ygcrpupypq2p3` (`cost_scheme_id`),
  KEY `FK31irmee05j6j4hesxp3eup373` (`nurse_work_id`),
  KEY `FKnw9dk00y4tcsqkrcrj2gci8nf` (`old_people_id`),
  KEY `FK4ws4e5s15n7yyan9kdcrvrykk` (`room_id`),
  KEY `FKfxmmy2y73p1s241si3cundtm5` (`bead_house_id`),
  CONSTRAINT `FK31irmee05j6j4hesxp3eup373` FOREIGN KEY (`nurse_work_id`) REFERENCES `ylrc_nurse_work` (`id`),
  CONSTRAINT `FK4ws4e5s15n7yyan9kdcrvrykk` FOREIGN KEY (`room_id`) REFERENCES `ylrc_room` (`id`),
  CONSTRAINT `FK6uss5hf0mm65ml7gtxr1w6ooq` FOREIGN KEY (`building_id`) REFERENCES `ylrc_building` (`id`),
  CONSTRAINT `FK7gwul6lpa4r3ygcrpupypq2p3` FOREIGN KEY (`cost_scheme_id`) REFERENCES `ylrc_cost_scheme` (`id`),
  CONSTRAINT `FKfxmmy2y73p1s241si3cundtm5` FOREIGN KEY (`bead_house_id`) REFERENCES `ylrc_bead_house` (`id`),
  CONSTRAINT `FKnw9dk00y4tcsqkrcrj2gci8nf` FOREIGN KEY (`old_people_id`) REFERENCES `ylrc_old_people` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_check_out` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `cost_scheme_detail` varchar(255) DEFAULT NULL,
  `days` int(11) DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  `total_money` decimal(19,2) DEFAULT NULL,
  `check_in_id` bigint(20) DEFAULT NULL,
  `old_people_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKch1sx8vhf5ojhln8qmvn01nk5` (`check_in_id`),
  KEY `FKo57y1venell264b32bf8dvhwx` (`old_people_id`),
  CONSTRAINT `FKch1sx8vhf5ojhln8qmvn01nk5` FOREIGN KEY (`check_in_id`) REFERENCES `ylrc_check_in` (`id`),
  CONSTRAINT `FKo57y1venell264b32bf8dvhwx` FOREIGN KEY (`old_people_id`) REFERENCES `ylrc_old_people` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_cost_scheme` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `detail` longtext,
  `name` varchar(64) DEFAULT NULL,
  `select_number` int(11) DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  `total_money` decimal(19,2) DEFAULT NULL,
  `type` varchar(64) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_doctor` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `age` int(11) DEFAULT NULL,
  `department` varchar(16) DEFAULT NULL,
  `dno` varchar(64) DEFAULT NULL,
  `education` int(11) DEFAULT NULL,
  `email` varchar(64) DEFAULT NULL,
  `gender` int(11) DEFAULT NULL,
  `mobile` varchar(64) DEFAULT NULL,
  `name` varchar(64) DEFAULT NULL,
  `remark` varchar(255) DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_doctor_send_record` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `reason` varchar(25) DEFAULT NULL,
  `send_date` datetime DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  `doctor_id` bigint(20) DEFAULT NULL,
  `old_people_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKoetxclqeg1cxgkl0o7o23aq4g` (`doctor_id`),
  KEY `FKn1615tn9h9hvkpxnlfjnawfxf` (`old_people_id`),
  CONSTRAINT `FKn1615tn9h9hvkpxnlfjnawfxf` FOREIGN KEY (`old_people_id`) REFERENCES `ylrc_old_people` (`id`),
  CONSTRAINT `FKoetxclqeg1cxgkl0o7o23aq4g` FOREIGN KEY (`doctor_id`) REFERENCES `ylrc_doctor` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_family_es` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `days` int(11) DEFAULT NULL,
  `end_date` datetime DEFAULT NULL,
  `remark` varchar(255) DEFAULT NULL,
  `start_date` datetime DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  `total_cost` decimal(19,2) DEFAULT NULL,
  `cost_scheme_id` bigint(20) DEFAULT NULL,
  `old_people_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKp3reyky20a09o8urj0wbwm2ln` (`cost_scheme_id`),
  KEY `FKnj514rjf3caa60k9riqlt7d23` (`old_people_id`),
  CONSTRAINT `FKnj514rjf3caa60k9riqlt7d23` FOREIGN KEY (`old_people_id`) REFERENCES `ylrc_old_people` (`id`),
  CONSTRAINT `FKp3reyky20a09o8urj0wbwm2ln` FOREIGN KEY (`cost_scheme_id`) REFERENCES `ylrc_cost_scheme` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_gift_collection` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `integral` int(11) DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  `redeem_id` bigint(20) DEFAULT NULL,
  `user_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKakcyeyb2pqy823bnii6i74qq7` (`redeem_id`),
  KEY `FK53yby0w36e6blfikelcocsbkb` (`user_id`),
  CONSTRAINT `FK53yby0w36e6blfikelcocsbkb` FOREIGN KEY (`user_id`) REFERENCES `ylrc_user` (`id`),
  CONSTRAINT `FKakcyeyb2pqy823bnii6i74qq7` FOREIGN KEY (`redeem_id`) REFERENCES `ylrc_redeem` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_go_out` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `cause` varchar(64) DEFAULT NULL,
  `end_date` datetime DEFAULT NULL,
  `start_date` datetime DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  `old_people_id` bigint(20) DEFAULT NULL,
  `relatives_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKk171522drijekv6f5h9jlb5u7` (`old_people_id`),
  KEY `FK16d8kjw67ewvj4xbvw9h04lpk` (`relatives_id`),
  CONSTRAINT `FK16d8kjw67ewvj4xbvw9h04lpk` FOREIGN KEY (`relatives_id`) REFERENCES `ylrc_relatives` (`id`),
  CONSTRAINT `FKk171522drijekv6f5h9jlb5u7` FOREIGN KEY (`old_people_id`) REFERENCES `ylrc_old_people` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_log` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `content` varchar(255) DEFAULT NULL,
  `ip` varchar(255) DEFAULT NULL,
  `operator_name` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=370 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_mail_settings` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `addressee` varchar(255) DEFAULT NULL,
  `auth_code` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `email_port` int(11) DEFAULT NULL,
  `smtp` varchar(255) DEFAULT NULL,
  `type` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_menu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `icon` varchar(32) DEFAULT NULL,
  `is_bitton` bit(1) NOT NULL,
  `is_show` bit(1) NOT NULL,
  `name` varchar(18) NOT NULL,
  `sort` int(11) NOT NULL,
  `url` varchar(128) DEFAULT NULL,
  `parent_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKsbtnjocfrq29e8taxdwo21gic` (`parent_id`),
  CONSTRAINT `FKsbtnjocfrq29e8taxdwo21gic` FOREIGN KEY (`parent_id`) REFERENCES `ylrc_menu` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=115 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_notice` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `content` longtext,
  `sort` int(11) DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  `title` varchar(255) DEFAULT NULL,
  `type` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_nurse_work` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `address` varchar(64) DEFAULT NULL,
  `age` int(11) DEFAULT NULL,
  `card_id` varchar(128) DEFAULT NULL,
  `education` int(11) DEFAULT NULL,
  `gender` int(11) DEFAULT NULL,
  `mobile` varchar(64) DEFAULT NULL,
  `name` varchar(32) DEFAULT NULL,
  `no` varchar(64) DEFAULT NULL,
  `photo` varchar(64) DEFAULT NULL,
  `price` decimal(19,2) DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  `type` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_old_people` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `address` varchar(255) DEFAULT NULL,
  `age` int(11) DEFAULT NULL,
  `birthday` datetime DEFAULT NULL,
  `card_id` varchar(64) DEFAULT NULL,
  `gender` int(11) DEFAULT NULL,
  `health_status` int(11) DEFAULT NULL,
  `hobby` varchar(255) DEFAULT NULL,
  `info` varchar(255) DEFAULT NULL,
  `mobile` varchar(32) DEFAULT NULL,
  `name` varchar(32) DEFAULT NULL,
  `native_place` varchar(12) DEFAULT NULL,
  `no` varchar(128) DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_order_auth` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `mac` varchar(32) DEFAULT NULL,
  `order_sn` varchar(18) NOT NULL,
  `phone` varchar(12) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_redeem` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `integral` int(11) DEFAULT NULL,
  `name` varchar(64) DEFAULT NULL,
  `number` int(11) DEFAULT NULL,
  `photo` varchar(64) DEFAULT NULL,
  `remark` varchar(255) DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  `type` varchar(64) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_relatives` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `address` varchar(64) DEFAULT NULL,
  `age` varchar(5) DEFAULT NULL,
  `card_id` varchar(64) DEFAULT NULL,
  `company_name` varchar(64) DEFAULT NULL,
  `company_phone` varchar(64) DEFAULT NULL,
  `gender` int(11) DEFAULT NULL,
  `mobile` varchar(64) DEFAULT NULL,
  `name` varchar(16) DEFAULT NULL,
  `relation` varchar(12) DEFAULT NULL,
  `old_people_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK9qi57wqi276g8avsjpo138n8h` (`old_people_id`),
  CONSTRAINT `FK9qi57wqi276g8avsjpo138n8h` FOREIGN KEY (`old_people_id`) REFERENCES `ylrc_old_people` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_role` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `name` varchar(16) NOT NULL,
  `remark` varchar(255) DEFAULT NULL,
  `status` int(11) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_role_authority` (
  `role_id` bigint(20) NOT NULL,
  `authority_id` bigint(20) NOT NULL,
  KEY `FKqmkytmw1bgy8xmncq8ia9ndgp` (`authority_id`),
  KEY `FKhkjs3m4uqu6tcagumh2upimne` (`role_id`),
  CONSTRAINT `FKhkjs3m4uqu6tcagumh2upimne` FOREIGN KEY (`role_id`) REFERENCES `ylrc_role` (`id`),
  CONSTRAINT `FKqmkytmw1bgy8xmncq8ia9ndgp` FOREIGN KEY (`authority_id`) REFERENCES `ylrc_menu` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_room` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `bed_number` int(11) DEFAULT NULL,
  `default_number` int(11) DEFAULT NULL,
  `floor` int(11) DEFAULT NULL,
  `remark` varchar(255) DEFAULT NULL,
  `room_number` varchar(64) DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  `building_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKfw0mjc4h8ry87hpqco7r2qb8m` (`building_id`),
  CONSTRAINT `FKfw0mjc4h8ry87hpqco7r2qb8m` FOREIGN KEY (`building_id`) REFERENCES `ylrc_building` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_safe_settings` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `content` varchar(255) DEFAULT NULL,
  `num` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_send_record` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `complete_date` datetime DEFAULT NULL,
  `integral` int(11) DEFAULT NULL,
  `reason` varchar(25) DEFAULT NULL,
  `send_date` datetime DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  `old_people_id` bigint(20) DEFAULT NULL,
  `user_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKdmq873lsehhvrp2b6bat0x2y` (`old_people_id`),
  KEY `FKd7q665g4eeracx27p9nmnfagy` (`user_id`),
  CONSTRAINT `FKd7q665g4eeracx27p9nmnfagy` FOREIGN KEY (`user_id`) REFERENCES `ylrc_user` (`id`),
  CONSTRAINT `FKdmq873lsehhvrp2b6bat0x2y` FOREIGN KEY (`old_people_id`) REFERENCES `ylrc_old_people` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_site_settings` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `bah` varchar(255) DEFAULT NULL,
  `copyright` varchar(255) DEFAULT NULL,
  `describes` varchar(255) DEFAULT NULL,
  `key_word` varchar(255) DEFAULT NULL,
  `logo` varchar(255) DEFAULT NULL,
  `site_name` varchar(255) DEFAULT NULL,
  `upload_url` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_transfer_room` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `days` int(11) DEFAULT NULL,
  `new_end_date` datetime DEFAULT NULL,
  `new_start_date` datetime DEFAULT NULL,
  `remark` varchar(255) DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  `total_cost` decimal(19,2) DEFAULT NULL,
  `bead_house_id` bigint(20) DEFAULT NULL,
  `building_id` bigint(20) DEFAULT NULL,
  `check_in` bigint(20) DEFAULT NULL,
  `cost_scheme_id` bigint(20) DEFAULT NULL,
  `nurse_work_id` bigint(20) DEFAULT NULL,
  `old_people_id` bigint(20) DEFAULT NULL,
  `room_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKmocx5pl2rxd7otp5rbmtjukdl` (`bead_house_id`),
  KEY `FK5l4x86ulfbwjx5banalpxpelk` (`building_id`),
  KEY `FKfxl2mhd6enx3uhneg3p3h7lya` (`check_in`),
  KEY `FKpm48ta9gkglrap3iqepxc3x9v` (`cost_scheme_id`),
  KEY `FK5hmb6nmgqj76r197ej6o31kdk` (`nurse_work_id`),
  KEY `FKkb0985lrjhs5229309equhr5t` (`old_people_id`),
  KEY `FK2b45x4as6yukhn88niift6yid` (`room_id`),
  CONSTRAINT `FK2b45x4as6yukhn88niift6yid` FOREIGN KEY (`room_id`) REFERENCES `ylrc_room` (`id`),
  CONSTRAINT `FK5hmb6nmgqj76r197ej6o31kdk` FOREIGN KEY (`nurse_work_id`) REFERENCES `ylrc_nurse_work` (`id`),
  CONSTRAINT `FK5l4x86ulfbwjx5banalpxpelk` FOREIGN KEY (`building_id`) REFERENCES `ylrc_building` (`id`),
  CONSTRAINT `FKfxl2mhd6enx3uhneg3p3h7lya` FOREIGN KEY (`check_in`) REFERENCES `ylrc_check_in` (`id`),
  CONSTRAINT `FKkb0985lrjhs5229309equhr5t` FOREIGN KEY (`old_people_id`) REFERENCES `ylrc_old_people` (`id`),
  CONSTRAINT `FKmocx5pl2rxd7otp5rbmtjukdl` FOREIGN KEY (`bead_house_id`) REFERENCES `ylrc_bead_house` (`id`),
  CONSTRAINT `FKpm48ta9gkglrap3iqepxc3x9v` FOREIGN KEY (`cost_scheme_id`) REFERENCES `ylrc_cost_scheme` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `email` varchar(16) NOT NULL,
  `head_pic` varchar(255) NOT NULL,
  `mobile` varchar(16) NOT NULL,
  `name` varchar(12) NOT NULL,
  `password` varchar(16) NOT NULL,
  `sex` int(11) NOT NULL,
  `status` int(11) NOT NULL,
  `role_id` bigint(20) DEFAULT NULL,
  `integral` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKg09b8o67eu61st68rv6nk8npj` (`role_id`),
  CONSTRAINT `FKg09b8o67eu61st68rv6nk8npj` FOREIGN KEY (`role_id`) REFERENCES `ylrc_role` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8;

CREATE TABLE `ylrc_visit` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `age` int(11) DEFAULT NULL,
  `gender` int(11) DEFAULT NULL,
  `leave_date` datetime DEFAULT NULL,
  `mobile` varchar(64) DEFAULT NULL,
  `name` varchar(64) DEFAULT NULL,
  `personal_number` int(11) DEFAULT NULL,
  `remark` varchar(255) DEFAULT NULL,
  `visit_date` datetime DEFAULT NULL,
  `old_people_id` bigint(20) DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK64lu4naxqlxdyfgv22v8rwg0b` (`old_people_id`),
  CONSTRAINT `FK64lu4naxqlxdyfgv22v8rwg0b` FOREIGN KEY (`old_people_id`) REFERENCES `ylrc_old_people` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8;