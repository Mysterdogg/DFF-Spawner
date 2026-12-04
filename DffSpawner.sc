{$CLEO .cs}
Alloc($PLAYER_CHAR, 2)
Alloc($PLAYER_ACTOR, 3)

script_name "DFFSPWN"
3@ = 0
13@ = 0
14@ = 0
15@ = -1
gosub @DFFSPWN_2899
gosub @DFFSPWN_247

:DFFSPWN_53
wait 0
gosub @DFFSPWN_163
if 
  0@ == 1
goto_if_false @DFFSPWN_53
if 
  is_player_playing $PLAYER_CHAR
goto_if_false @DFFSPWN_53
gosub @DFFSPWN_492
if 
  14@ == 1
goto_if_false @DFFSPWN_53
if 
  is_int_lvar_greater_or_equal_to_int_lvar TIMERA >= 5@
goto_if_false @DFFSPWN_53
14@ = 0
gosub @DFFSPWN_1296
goto @DFFSPWN_53

:DFFSPWN_163
if 
  2@ > 0
goto_if_false @DFFSPWN_245
if 
  is_key_pressed 2@
goto_if_false @DFFSPWN_245

:DFFSPWN_197
wait 0
if 
  is_key_pressed 2@
goto_if_false @DFFSPWN_224
goto @DFFSPWN_197

:DFFSPWN_224
3@ = 1
gosub @DFFSPWN_2899
gosub @DFFSPWN_247

:DFFSPWN_245
return 

:DFFSPWN_247
if 
  1@ == 1
goto_if_false @DFFSPWN_490
20@ = get_label_pointer @DFFSPWN_4725
if 
  0@ == 1
goto_if_false @DFFSPWN_434
if 
  3@ == 1
goto_if_false @DFFSPWN_358
string_format 20@ {format} "~y~DFF SPAWNER 1.0.0~w~ reloaded"
goto @DFFSPWN_477

:DFFSPWN_358
string_format 20@ {format} "~y~DFF SPAWNER 1.0.0~w~ on: type a vehicle or weapon dff name"
goto @DFFSPWN_477

:DFFSPWN_434
string_format 20@ {format} "~y~DFF SPAWNER 1.0.0~w~ off (AZ5=0)"

:DFFSPWN_477
print_formatted_now "%s" {time} 3000 {args} 20@ 

:DFFSPWN_490
return 

:DFFSPWN_492
20@ = get_label_pointer @DFFSPWN_4354

:DFFSPWN_502
21@ = read_memory 20@ {size} 1 {vp} False
if 
  21@ > 0
goto_if_false @DFFSPWN_650
22@ = 0
if 
  is_key_pressed 21@
goto_if_false @DFFSPWN_562
22@ = 1

:DFFSPWN_562
23@ = get_label_pointer @DFFSPWN_4392
add_int_lvar_to_int_lvar 23@ += 21@
24@ = read_memory 23@ {size} 1 {vp} False
write_memory 23@ {size} 1 {value} 22@ {vp} False
if and
  22@ == 1
  24@ == 0
goto_if_false @DFFSPWN_636
gosub @DFFSPWN_652

:DFFSPWN_636
20@ += 1
goto @DFFSPWN_502

:DFFSPWN_650
return 

:DFFSPWN_652
set_lvar_int_to_lvar_int 25@ = 21@
if and
  21@ >= 65
  90 >= 21@
goto_if_false @DFFSPWN_692
25@ += 32

:DFFSPWN_692
if 
  21@ == 189
goto_if_false @DFFSPWN_718
25@ = 95

:DFFSPWN_718
if 
  13@ >= 31
goto_if_false @DFFSPWN_831
26@ = get_label_pointer @DFFSPWN_4648
22@ = 0

:DFFSPWN_753
set_lvar_int_to_lvar_int 27@ = 26@
27@ += 1
23@ = read_memory 27@ {size} 1 {vp} False
write_memory 26@ {size} 1 {value} 23@ {vp} False
26@ += 1
22@ += 1
if 
  22@ >= 30
goto_if_false @DFFSPWN_753
13@ = 30

:DFFSPWN_831
26@ = get_label_pointer @DFFSPWN_4648
add_int_lvar_to_int_lvar 26@ += 13@
write_memory 26@ {size} 1 {value} 25@ {vp} False
26@ += 1
write_memory 26@ {size} 1 {value} 0 {vp} False
13@ += 1
14@ = 1
TIMERA = 0
26@ = get_label_pointer @DFFSPWN_4693
27@ = read_memory 26@ {size} 4 {vp} False
27@ += 1
write_memory 26@ {size} 4 {value} 27@ {vp} False
21@ = get_label_pointer @DFFSPWN_4680

:DFFSPWN_951
22@ = read_memory 21@ {size} 1 {vp} False
if 
  22@ == 0
goto_if_false @DFFSPWN_1016
23@ = get_label_pointer @DFFSPWN_4693
23@ += 4
write_memory 23@ {size} 4 {value} 1 {vp} False
goto @DFFSPWN_1056

:DFFSPWN_1016
if 
  is_int_lvar_equal_to_int_lvar 22@ == 25@
goto_if_false @DFFSPWN_1042
goto @DFFSPWN_1056

:DFFSPWN_1042
21@ += 1
goto @DFFSPWN_951

:DFFSPWN_1056
if 
  30@ == 1
goto_if_false @DFFSPWN_1107
26@ = get_label_pointer @DFFSPWN_4648
print_formatted_now "~y~>~w~ %s" {time} 1000 {args} 26@ 
return 

:DFFSPWN_1107
26@ = get_label_pointer @DFFSPWN_4705
26@ += 0
22@ = read_memory 26@ {size} 4 {vp} False
if 
  22@ == 1
goto_if_false @DFFSPWN_1294
if 
  27@ >= 3
goto_if_false @DFFSPWN_1294
23@ = get_label_pointer @DFFSPWN_4693
23@ += 4
22@ = read_memory 23@ {size} 4 {vp} False
if 
  22@ == 1
goto_if_false @DFFSPWN_1294
23@ = get_label_pointer @DFFSPWN_4693
23@ += 8
write_memory 23@ {size} 4 {value} 1 {vp} False
set_lvar_int_to_lvar_int 23@ = 5@
23@ += 1000
print_formatted_now "~y~Identifying model..." {time} 23@

:DFFSPWN_1294
return 

:DFFSPWN_1296
set_lvar_int_to_lvar_int 20@ = 13@

:DFFSPWN_1304
if 
  is_int_lvar_greater_or_equal_to_int_lvar 20@ >= 4@
goto_if_false @DFFSPWN_1635
21@ = get_label_pointer @DFFSPWN_4648
add_int_lvar_to_int_lvar 21@ += 13@
sub_int_lvar_from_int_lvar 21@ -= 20@
22@ = get_label_pointer @DFFSPWN_4721
write_memory 22@ {size} 4 {value} -1 {vp} False
call_function_return 5003584 {numArgs} 2 {pop} 2 {args} 22@ {var_funcRet} 21@ 25@ 
if 
  25@ == 0
goto_if_false @DFFSPWN_1416
goto @DFFSPWN_1586

:DFFSPWN_1416
28@ = read_memory 22@ {size} 4 {vp} False
26@ = read_memory 25@ {size} 4 {vp} False
26@ += 16
26@ = read_memory 26@ {size} 4 {vp} False
call_method_return 26@ {struct} 25@ {numArgs} 0 {pop} 0 {args} 26@ {var_funcRet} 
26@ = 255 & 26@
set_lvar_int_to_lvar_int 27@ = 21@
if and
  26@ == 6
  10@ == 1
goto_if_false @DFFSPWN_1540
gosub @DFFSPWN_1824
gosub @DFFSPWN_2034
goto @DFFSPWN_1600

:DFFSPWN_1540
if and
  26@ == 4
  11@ == 1
goto_if_false @DFFSPWN_1586
gosub @DFFSPWN_1824
gosub @DFFSPWN_2652
goto @DFFSPWN_1600

:DFFSPWN_1586
20@ -= 1
goto @DFFSPWN_1304

:DFFSPWN_1600
13@ = 0
21@ = get_label_pointer @DFFSPWN_4648
write_memory 21@ {size} 1 {value} 0 {vp} False
goto @DFFSPWN_1755

:DFFSPWN_1635
21@ = get_label_pointer @DFFSPWN_4693
21@ += 8
22@ = read_memory 21@ {size} 4 {vp} False
if 
  22@ == 1
goto_if_false @DFFSPWN_1755
21@ = get_label_pointer @DFFSPWN_4705
21@ += 8
22@ = read_memory 21@ {size} 4 {vp} False
if 
  22@ == 1
goto_if_false @DFFSPWN_1755
print_formatted_now "~r~Model not found" {time} 12@

:DFFSPWN_1755
21@ = get_label_pointer @DFFSPWN_4693
write_memory 21@ {size} 4 {value} 0 {vp} False
21@ += 4
write_memory 21@ {size} 4 {value} 0 {vp} False
21@ = get_label_pointer @DFFSPWN_4693
21@ += 8
write_memory 21@ {size} 4 {value} 0 {vp} False
return 

:DFFSPWN_1824
22@ = get_label_pointer @DFFSPWN_4705
22@ += 4
23@ = read_memory 22@ {size} 4 {vp} False
if 
  23@ == 1
goto_if_false @DFFSPWN_1955
print_formatted_now "~y~Model found:~w~ %s" {time} 3000 {args} 27@ 
22@ = get_label_pointer @DFFSPWN_4705
22@ += 12
23@ = read_memory 22@ {size} 4 {vp} False
if 
  23@ > 0
goto_if_false @DFFSPWN_1955
wait 23@

:DFFSPWN_1955
return 

:DFFSPWN_1957
request_model 28@
load_all_models_now 
22@ = 0
23@ = 0

:DFFSPWN_1978
if 
  has_model_loaded 28@
goto_if_false @DFFSPWN_2003
22@ = 1
return 

:DFFSPWN_2003
wait 0
23@ += 1
if 
  23@ >= 120
goto_if_false @DFFSPWN_1978
return 

:DFFSPWN_2034
gosub @DFFSPWN_1957
if 
  22@ == 1
goto_if_false @DFFSPWN_2566
24@ = 0
set_lvar_float_to_lvar_float 31@ = 6@
if 
  is_char_in_any_car $PLAYER_ACTOR
goto_if_false @DFFSPWN_2123
24@ = store_car_char_is_in_no_save $PLAYER_ACTOR
19@ = get_car_heading 24@
31@ += 4.0
goto @DFFSPWN_2131

:DFFSPWN_2123
19@ = get_char_heading $PLAYER_ACTOR

:DFFSPWN_2131
16@, 17@, 18@ = get_offset_from_char_in_world_coords $PLAYER_ACTOR {xOffset} 0.0 {yOffset} 31@ {zOffset} 0.0
18@ += 3.0
18@ = get_ground_z_for_3d_coord 16@ {y} 17@ {z} 18@
if 
  is_this_model_a_boat 28@
goto_if_false @DFFSPWN_2238
31@ = get_water_height_at_coords 16@ {y} 17@ {waves} False
if 
  is_float_lvar_greater_than_float_lvar 31@ > 18@
goto_if_false @DFFSPWN_2238
set_lvar_float_to_lvar_float 18@ = 31@

:DFFSPWN_2238
if and
  7@ == 1
  24@ <> 0
goto_if_false @DFFSPWN_2270
gosub @DFFSPWN_2618

:DFFSPWN_2270
if 
  8@ == 1
goto_if_false @DFFSPWN_2360
if 
  15@ == -1
goto_if_false @DFFSPWN_2313
goto @DFFSPWN_2360

:DFFSPWN_2313
if 
  does_vehicle_exist 15@
goto_if_false @DFFSPWN_2360
if 
  is_char_in_car $PLAYER_ACTOR {vehicle} 15@
goto_if_false @DFFSPWN_2355
goto @DFFSPWN_2360

:DFFSPWN_2355
delete_car 15@

:DFFSPWN_2360
clear_area 16@ {y} 17@ {z} 18@ {radius} 3.0 {clearParticles} False
15@ = create_car 28@ {x} 16@ {y} 17@ {z} 18@
set_car_heading 15@ {heading} 19@
26@ = get_area_visible 
set_vehicle_area_visible 15@ {interiorId} 26@
mark_model_as_no_longer_needed 28@
if 
  7@ == 1
goto_if_false @DFFSPWN_2451
warp_char_into_car $PLAYER_ACTOR {vehicle} 15@
restore_camera_jumpcut 
set_camera_behind_player 

:DFFSPWN_2451
if 
  29@ == 1
goto_if_false @DFFSPWN_2474
mark_car_as_no_longer_needed 15@

:DFFSPWN_2474
set_lvar_int_to_lvar_int 24@ = 25@
24@ += 50
call_method_return 6946896 {struct} 12694336 {numArgs} 1 {pop} 0 {args} 24@ {var_funcRet} 24@ 
print_formatted_now "~y~Model spawned:~w~ %s (%s, ID %d)" {time} 12@ {args} 24@ 27@ 28@ 
return 

:DFFSPWN_2566
mark_model_as_no_longer_needed 28@
print_formatted_now "~r~Could not load~w~ %s (ID %d)" {time} 12@ {args} 27@ 28@ 
return 

:DFFSPWN_2618
set_lvar_float_to_lvar_float 31@ = 18@
31@ += 1.0
warp_char_from_car_to_coord $PLAYER_ACTOR {x} 16@ {y} 17@ {z} 31@
return 

:DFFSPWN_2652
set_lvar_int_to_lvar_int 26@ = 25@
26@ += 36
24@ = read_memory 26@ {size} 4 {vp} False
if and
  24@ >= 1
  46 >= 24@
goto_if_false @DFFSPWN_2839
gosub @DFFSPWN_1957
if 
  22@ == 1
goto_if_false @DFFSPWN_2566
give_weapon_to_char $PLAYER_ACTOR {weaponType} 24@ {ammo} 9@
if 
  is_char_in_any_car $PLAYER_ACTOR
goto_if_false @DFFSPWN_2763
goto @DFFSPWN_2771

:DFFSPWN_2763
set_current_char_weapon $PLAYER_ACTOR {weaponType} 24@

:DFFSPWN_2771
mark_model_as_no_longer_needed 28@
print_formatted_now "~y~Model spawned:~w~ %s (weapon %d, ammo %d)" {time} 12@ {args} 27@ 24@ 9@ 
return 

:DFFSPWN_2839
print_formatted_now "~r~No weapon:~w~ %s is not linked in weapon.dat" {time} 12@ {args} 27@ 
return 

:DFFSPWN_2899
0@ = 1
1@ = 1
2@ = 121
4@ = 2
5@ = 700
6@ = 5.0
7@ = 1
8@ = 1
9@ = 500
10@ = 1
11@ = 1
12@ = 2500
29@ = 1
30@ = 0
if 
  20@ = read_int_from_ini_file "cleo\DffSpawner.ini" {section} "General" {key} "AZ5"
goto_if_false @DFFSPWN_3062
set_lvar_int_to_lvar_int 0@ = 20@

:DFFSPWN_3062
if 
  20@ = read_int_from_ini_file "cleo\DffSpawner.ini" {section} "General" {key} "ShowStatus"
goto_if_false @DFFSPWN_3128
set_lvar_int_to_lvar_int 1@ = 20@

:DFFSPWN_3128
if 
  20@ = read_int_from_ini_file "cleo\DffSpawner.ini" {section} "General" {key} "ReloadKey"
goto_if_false @DFFSPWN_3193
set_lvar_int_to_lvar_int 2@ = 20@

:DFFSPWN_3193
if 
  20@ = read_int_from_ini_file "cleo\DffSpawner.ini" {section} "Typing" {key} "MinLength"
goto_if_false @DFFSPWN_3257
set_lvar_int_to_lvar_int 4@ = 20@

:DFFSPWN_3257
if 
  20@ = read_int_from_ini_file "cleo\DffSpawner.ini" {section} "Typing" {key} "Delay"
goto_if_false @DFFSPWN_3317
set_lvar_int_to_lvar_int 5@ = 20@

:DFFSPWN_3317
if 
  20@ = read_int_from_ini_file "cleo\DffSpawner.ini" {section} "Typing" {key} "ShowTyping"
goto_if_false @DFFSPWN_3382
set_lvar_int_to_lvar_int 30@ = 20@

:DFFSPWN_3382
if 
  20@ = read_int_from_ini_file "cleo\DffSpawner.ini" {section} "Typing" {key} "TextTime"
goto_if_false @DFFSPWN_3445
set_lvar_int_to_lvar_int 12@ = 20@

:DFFSPWN_3445
if 
  20@ = read_int_from_ini_file "cleo\DffSpawner.ini" {section} "Vehicles" {key} "Enabled"
goto_if_false @DFFSPWN_3509
set_lvar_int_to_lvar_int 10@ = 20@

:DFFSPWN_3509
if 
  16@ = read_float_from_ini_file "cleo\DffSpawner.ini" {section} "Vehicles" {key} "Distance"
goto_if_false @DFFSPWN_3574
set_lvar_float_to_lvar_float 6@ = 16@

:DFFSPWN_3574
if 
  20@ = read_int_from_ini_file "cleo\DffSpawner.ini" {section} "Vehicles" {key} "PutPlayerInside"
goto_if_false @DFFSPWN_3646
set_lvar_int_to_lvar_int 7@ = 20@

:DFFSPWN_3646
if 
  20@ = read_int_from_ini_file "cleo\DffSpawner.ini" {section} "Vehicles" {key} "DeletePrevious"
goto_if_false @DFFSPWN_3717
set_lvar_int_to_lvar_int 8@ = 20@

:DFFSPWN_3717
if 
  20@ = read_int_from_ini_file "cleo\DffSpawner.ini" {section} "Vehicles" {key} "MarkAsNormal"
goto_if_false @DFFSPWN_3786
set_lvar_int_to_lvar_int 29@ = 20@

:DFFSPWN_3786
if 
  20@ = read_int_from_ini_file "cleo\DffSpawner.ini" {section} "Weapons" {key} "Enabled"
goto_if_false @DFFSPWN_3849
set_lvar_int_to_lvar_int 11@ = 20@

:DFFSPWN_3849
if 
  20@ = read_int_from_ini_file "cleo\DffSpawner.ini" {section} "Weapons" {key} "Ammo"
goto_if_false @DFFSPWN_3909
set_lvar_int_to_lvar_int 9@ = 20@

:DFFSPWN_3909
21@ = get_label_pointer @DFFSPWN_4705
write_memory 21@ {size} 4 {value} 1 {vp} False
21@ += 4
write_memory 21@ {size} 4 {value} 1 {vp} False
21@ += 4
write_memory 21@ {size} 4 {value} 1 {vp} False
21@ += 4
write_memory 21@ {size} 4 {value} 500 {vp} False
21@ = get_label_pointer @DFFSPWN_4705
if 
  20@ = read_int_from_ini_file "cleo\DffSpawner.ini" {section} "Messages" {key} "Identifying"
goto_if_false @DFFSPWN_4067
write_memory 21@ {size} 4 {value} 20@ {vp} False

:DFFSPWN_4067
21@ += 4
if 
  20@ = read_int_from_ini_file "cleo\DffSpawner.ini" {section} "Messages" {key} "Found"
goto_if_false @DFFSPWN_4140
write_memory 21@ {size} 4 {value} 20@ {vp} False

:DFFSPWN_4140
21@ += 4
if 
  20@ = read_int_from_ini_file "cleo\DffSpawner.ini" {section} "Messages" {key} "NotFound"
goto_if_false @DFFSPWN_4216
write_memory 21@ {size} 4 {value} 20@ {vp} False

:DFFSPWN_4216
21@ += 4
if 
  20@ = read_int_from_ini_file "cleo\DffSpawner.ini" {section} "Messages" {key} "FoundTime"
goto_if_false @DFFSPWN_4293
write_memory 21@ {size} 4 {value} 20@ {vp} False

:DFFSPWN_4293
if 
  4@ >= 2
goto_if_false @DFFSPWN_4318
goto @DFFSPWN_4325

:DFFSPWN_4318
4@ = 2

:DFFSPWN_4325
if 
  5@ >= 100
goto_if_false @DFFSPWN_4345
return 

:DFFSPWN_4345
5@ = 100
return 

:DFFSPWN_4354
hex
 41 42 43 44 45 46 47 48 49 4A 4B 4C 4D 4E 4F 50
 51 52 53 54 55 56 57 58 59 5A 30 31 32 33 34 35
 36 37 38 39 BD 00
end

:DFFSPWN_4392
hex
 00(256)
end

:DFFSPWN_4648
hex
 00(32)
end

:DFFSPWN_4680
hex
 "wasdfcqeghyn" 00
end

:DFFSPWN_4693
hex
 00(12)
end

:DFFSPWN_4705
hex
 01 00 00 00 01 00 00 00 01 00 00 00 F4 01 00 00
end

:DFFSPWN_4721
hex
 00(4)
end

:DFFSPWN_4725
hex
 00(128)
end
