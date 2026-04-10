
Imports System.Security.Cryptography

Public Class FrmBaiTap


    ' Lưu kích thước gốc của form
    Private originalSize As Size
    ' Lưu thông tin gốc của tất cả controls
    Private originalControls As New Dictionary(Of Control, ControlInfo)

    Private Structure ControlInfo
        Dim Bounds As Rectangle
        Dim FontSize As Single
    End Structure

    Private Sub SaveControlInfo(controls As Control.ControlCollection)
        For Each ctrl As Control In controls
            originalControls(ctrl) = New ControlInfo With {
                .Bounds = ctrl.Bounds,
                .FontSize = ctrl.Font.Size
            }
            ' Đệ quy cho controls lồng nhau (GroupBox, Panel,...)
            If ctrl.Controls.Count > 0 Then
                SaveControlInfo(ctrl.Controls)
            End If
        Next
    End Sub

    Private Sub Form1_Resize(sender As Object, e As EventArgs) Handles MyBase.Resize
        If originalSize.Width = 0 OrElse originalSize.Height = 0 Then Return

        ' Tính tỷ lệ scale
        Dim scaleX As Single = Me.ClientSize.Width / originalSize.Width
        Dim scaleY As Single = Me.ClientSize.Height / originalSize.Height

        ' Scale tất cả controls
        ScaleControls(Me.Controls, scaleX, scaleY)
    End Sub

    Private Sub ScaleControls(controls As Control.ControlCollection, scaleX As Single, scaleY As Single)
        For Each ctrl As Control In controls
            If originalControls.ContainsKey(ctrl) Then
                Dim info As ControlInfo = originalControls(ctrl)

                ' Scale vị trí và kích thước
                ctrl.SetBounds(
                    CInt(info.Bounds.X * scaleX),
                    CInt(info.Bounds.Y * scaleY),
                    CInt(info.Bounds.Width * scaleX),
                    CInt(info.Bounds.Height * scaleY)
                )

                ' Scale cỡ chữ
                Dim newFontSize As Single = info.FontSize * Math.Min(scaleX, scaleY)
                If newFontSize > 0 Then
                    ctrl.Font = New Font(ctrl.Font.FontFamily, newFontSize, ctrl.Font.Style)
                End If

                ' Đệ quy cho controls lồng nhau
                If ctrl.Controls.Count > 0 Then
                    ScaleControls(ctrl.Controls, scaleX, scaleY)
                End If
            End If
        Next
    End Sub








    Public BaiDuocChon As Integer

    Private Sub FrmBaiTap_Load(sender As Object, e As EventArgs) Handles MyBase.Load
        Me.BackgroundImage = My.Resources.math
        Me.BackgroundImageLayout = ImageLayout.Stretch

        PictureBox1.Image = My.Resources.rose

        ' Lưu kích thước gốc khi form load
        originalSize = Me.ClientSize
        ' Lưu thông tin tất cả controls
        SaveControlInfo(Me.Controls)


        lblTenBai.Text = "Bài " & (BaiDuocChon + 1)

        Select Case BaiDuocChon
            Case 0
                lblDeBai.Text = "Bài 1: S = 1 - 1/2 + 1/3 - ... ± 1/n"
            Case 1
                lblDeBai.Text = "Bài 2: S = -1 + 1/2 - 1/3 + ... ± 1/n"
            Case 2
                lblDeBai.Text = "Bài 3: S = 1 + 1/2! + 1/3! + ... + 1/n!"
            Case 3
                lblDeBai.Text = "Bài 4: S = 1 - 1/2! + 1/3! - ... ± 1/n!"
            Case 4
                lblDeBai.Text = "Bài 5: S = -1 + 1/2! - 1/3! + ... ± 1/n!"
            Case 5
                lblDeBai.Text = "Bài 6: Tính tổng n số nguyên"
            Case 6
                lblDeBai.Text = "Bài 7: Đếm số hoàn thiện"
            Case 7
                lblDeBai.Text = "Bài 8: Đếm số chẵn, lẻ"
            Case 8
                lblDeBai.Text = "Bài 9: Tổng các số chia hết cho 5"
            Case 9
                lblDeBai.Text = "Bài 10: Tìm max, min"
        End Select
    End Sub

    Function GiaiThua(n As Integer) As Double
        Dim gt As Double = 1
        For i = 1 To n
            gt *= i
        Next
        Return gt
    End Function

    Function LaSoHoanThien(n As Integer) As Boolean
        Dim tong As Integer = 0
        For i = 1 To n - 1
            If n Mod i = 0 Then tong += i
        Next
        Return tong = n
    End Function

    Private Sub btnTinh_Click(sender As Object, e As EventArgs) Handles btnTinh.Click
        Dim n As Integer = 0

        ' chỉ kiểm tra n cho bài 1 → 4
        If BaiDuocChon <= 4 Then
            If Not Integer.TryParse(txtN.Text, n) Or n <= 0 Then
                MessageBox.Show("Nhập n hợp lệ!")
                Exit Sub
            End If
        End If

        If BaiDuocChon >= 5 Then
            If txtDaySo.Text.Trim() = "" Then
                MessageBox.Show("Nhập dãy số!")
                Exit Sub
            End If
        End If
        Dim S As Double = 0
        Dim input As String = txtDaySo.Text
        Dim arr() As String = input.Split(" "c)
        Dim nums As New List(Of Integer)

        ' dùng cho bài 6 → 10
        For Each x In arr
            If IsNumeric(x) Then nums.Add(CInt(x))
        Next

        Select Case BaiDuocChon

        ' ===== BÀI 1 =====
            Case 0
                For i = 1 To n
                    S += ((-1) ^ (i + 1)) * (1 / i)
                Next
                lblKetQua.Text = S.ToString()

        ' ===== BÀI 2 =====
            Case 1
                For i = 1 To n
                    S += ((-1) ^ i) * (1 / i)
                Next
                lblKetQua.Text = S.ToString()

        ' ===== BÀI 3 =====
            Case 2
                S = 1
                For i = 2 To n
                    S += 1 / GiaiThua(i)
                Next
                lblKetQua.Text = S.ToString()

        ' ===== BÀI 4 =====
            Case 3
                For i = 1 To n
                    S += ((-1) ^ (i + 1)) * (1 / GiaiThua(i))
                Next
                lblKetQua.Text = S.ToString()

        ' ===== BÀI 5 =====
            Case 4
                For i = 1 To n
                    S += ((-1) ^ i) * (1 / GiaiThua(i))
                Next
                lblKetQua.Text = S.ToString()

        ' ===== BÀI 6 =====
            Case 5
                lblKetQua.Text = "Tổng = " & nums.Sum()

        ' ===== BÀI 7 =====
            Case 6
                Dim dem As Integer = 0
                For Each x In nums
                    If LaSoHoanThien(x) Then dem += 1
                Next
                lblKetQua.Text = "Số hoàn thiện: " & dem
        ' ===== BÀI 8 =====
            Case 7
                Dim chan As Integer = 0
                Dim le As Integer = 0

                For Each x In nums
                    If x Mod 2 = 0 Then
                        chan += 1
                    Else
                        le += 1
                    End If
                Next
                lblKetQua.Text = "Chẵn: " & chan & " | Lẻ: " & le
        ' ===== BÀI 9 =====
            Case 8
                Dim tong = nums.Where(Function(x) x Mod 5 = 0).Sum()
                lblKetQua.Text = "Tổng chia hết cho 5: " & tong

        ' ===== BÀI 10 =====
            Case 9
                If nums.Count > 0 Then
                    lblKetQua.Text = "Max = " & nums.Max() & " | Min = " & nums.Min()
                Else
                    lblKetQua.Text = "Không có dữ liệu"
                End If

        End Select
    End Sub

    Private Sub lblDeBai_TextChanged(sender As Object, e As EventArgs) Handles lblDeBai.TextChanged

    End Sub

    Private Sub lblTenBai_Click(sender As Object, e As EventArgs) Handles lblTenBai.Click

    End Sub

    Private Sub txtDaySo_TextChanged(sender As Object, e As EventArgs) Handles txtDaySo.TextChanged

    End Sub

    Private Sub PictureBox1_Click(sender As Object, e As EventArgs) Handles PictureBox1.Click

    End Sub
End Class