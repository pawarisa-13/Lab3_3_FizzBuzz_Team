# Team Workflow

## สมาชิก
| ชื่อ | รหัสนักศึกษา | อีเมล | Branch | รับผิดชอบ |
|---|---|---|---|---|
| นางสาวนันทพร ลุนทอง | 673380409-0 | nunthaporn.l@kkumail.com | Nunthaporn_4090 | Fizz (หาร 3 ลงตัว) |
| นางสาวปรายฝน ฮกเซ็ง | 673380591-5 | prayfon.h@kkumail.com | Prayfon_5915 | Buzz (หาร 5 ลงตัว) |
| นางสาวปวริศา สีดาชมภู | 673380592-3 | pawarisa.see@kkumail.com | Pawarisa_5923 | FizzBuzz (หาร 15 ลงตัว) + แสดงผล 1–100 |

## ภาพรวมการทำงานของทีม

ทุกคน**ทำงานไปพร้อมกัน**บน branch ของตนเอง ไม่ต้องรอใคร มีเพียงขั้นตอน **merge เข้า main** ที่ทำทีละคนตามลำดับ เพื่อลดปัญหา conflict

```mermaid
gitGraph
    commit id: "Initial commit"
    commit id: "Created TeamWorkflow.md"
    branch Nunthaporn_4090
    checkout main
    branch Prayfon_5915
    checkout main
    branch Pawarisa_5923
    checkout Nunthaporn_4090
    commit id: "RED: Fizz test"
    checkout Prayfon_5915
    commit id: "RED: Buzz test"
    checkout Pawarisa_5923
    commit id: "RED: FizzBuzz test"
    checkout Nunthaporn_4090
    commit id: "GREEN: Fizz"
    checkout Prayfon_5915
    commit id: "GREEN: Buzz"
    checkout Pawarisa_5923
    commit id: "GREEN: FizzBuzz"
    checkout main
    merge Nunthaporn_4090
    merge Prayfon_5915
    merge Pawarisa_5923
```

## วงจร TDD ที่ทีมใช้

```mermaid
flowchart LR
    R["🔴 RED<br/>เขียน test ที่ล้ม"] --> G["🟢 GREEN<br/>เขียนโค้ดให้ test ผ่าน"]
    G --> F["🔵 REFACTOR<br/>ปรับโค้ดให้สะอาด"]
    F --> R
```

## กระบวนการทำงาน

### 1. Clone repo และทำงานบน branch ของตนเองเท่านั้น
ทุกคน clone repo ของทีมมาที่เครื่อง แล้วย้ายไป branch ของตนเอง ห้ามแก้ไขบน `main` โดยตรง

```bash
git clone https://github.com/pawarisa-13/Lab3_3_FizzBuzz_Team.git
cd Lab3_3_FizzBuzz_Team
git checkout <branch ของตนเอง>
```

| สมาชิก | คำสั่ง |
|---|---|
| นันทพร | `git checkout Nunthaporn_4090` |
| ปรายฝน | `git checkout Prayfon_5915` |
| ปวริศา | `git checkout Pawarisa_5923` |

### 2. พัฒนาแบบ TDD: Red → Green → Refactor
เขียน test ก่อนเสมอ แล้วจึงเขียนโค้ดให้ test ผ่าน

**ตัวอย่าง (Fizz)**

🔴 RED: เขียน test ใน `Project/FizzBuzzTest.java` แล้วรัน ต้องล้ม
```java
@Test
void multipleOf3_returnsFizz() {
    assertEquals("Fizz", fb.convert(3));
}
```

🟢 GREEN: เพิ่มโค้ดใน `Project/FizzBuzz.java` ให้น้อยที่สุดที่ทำให้ test ผ่าน
```java
if (n % 3 == 0) return "Fizz";
```

🔵 REFACTOR: ปรับโค้ดให้อ่านง่ายโดยผลลัพธ์ไม่เปลี่ยน แล้วรัน test ซ้ำให้ยังผ่านทั้งหมด

### 3. Commit ทุกขั้นตอนของ TDD
ขึ้นต้นข้อความ commit ด้วย `RED:`, `GREEN:` หรือ `REFACTOR:` เพื่อให้เห็นใน history ว่าทำ TDD จริง

```bash
git status
git add Project/FizzBuzzTest.java
git commit -m "RED: add failing test for Fizz (multiple of 3)"

git add Project/FizzBuzz.java
git commit -m "GREEN: return Fizz for multiples of 3"

git add .
git commit -m "REFACTOR: clean up FizzBuzz condition"

git push origin <branch ของตนเอง>
```

ตัวอย่างข้อความ commit ของแต่ละคน

| สมาชิก | RED | GREEN |
|---|---|---|
| นันทพร | `RED: add failing test for Fizz` | `GREEN: return Fizz for multiples of 3` |
| ปรายฝน | `RED: add failing test for Buzz` | `GREEN: return Buzz for multiples of 5` |
| ปวริศา | `RED: add failing test for FizzBuzz` | `GREEN: return FizzBuzz for multiples of 15` |

### 4. ก่อน merge เข้า main ต้อง pull และรัน test ให้ผ่านทั้งหมด
ดึงงานล่าสุดของเพื่อนลงมาก่อน รัน test ทั้งหมดให้เป็นสีเขียว แล้วจึง merge และ push

```bash
git checkout main
git pull origin main
git merge <branch ของตนเอง>
# รัน test ทั้งหมดอีกครั้งให้ผ่าน
git push origin main
```

### 5. Merge ทีละคนตามลำดับ
ระหว่างพัฒนาทุกคนทำงานพร้อมกันได้ แต่เมื่อพร้อม merge ให้แจ้งในกลุ่มและ merge ทีละคนตามลำดับนี้
| ลำดับ | สมาชิก | Branch | งาน |
|---|---|---|---|
| 1 | นันทพร | Nunthaporn_4090 | Fizz |
| 2 | ปรายฝน | Prayfon_5915 | Buzz |
| 3 | ปวริศา | Pawarisa_5923 | FizzBuzz + แสดงผล 1–100 |

คนถัดไปต้อง `git pull origin main` ก่อน merge ทุกครั้ง

### 6. หากเกิด conflict ให้แก้ไขร่วมกันในทีม
เมื่อสองคนแก้บรรทัดเดียวกัน Git จะใส่เครื่องหมายไว้ในไฟล์ เช่น

```
<<<<<<< HEAD
if (n % 3 == 0) return "Fizz";
=======
if (n % 5 == 0) return "Buzz";
>>>>>>> Prayfon_5915
```

ทีมตกลงกันว่าจะเก็บโค้ดส่วนไหน แก้ให้ถูกต้องแล้วลบเครื่องหมาย `<<<<<<<`, `=======`, `>>>>>>>` ออก

```java
if (n % 3 == 0) return "Fizz";
if (n % 5 == 0) return "Buzz";
```

จากนั้นรัน test ให้ผ่าน แล้ว commit

```bash
git add Project/FizzBuzz.java
git commit -m "Resolve merge conflict between Fizz and Buzz"
git push origin main
```
