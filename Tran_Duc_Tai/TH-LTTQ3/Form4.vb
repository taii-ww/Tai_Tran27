Public Class Form4
    Private Sub btnTinh_Click(sender As Object, e As EventArgs) Handles btnTinh.Click
        Dim a As Double = Val(txtA.Text)
        Dim b As Double = Val(txtB.Text)
        Dim c As Double = Val(txtC.Text)

        If a = 0 Then
            txtKQ.Text = "Không phải PT bậc 2"
            Exit Sub
        End If

        Dim delta As Double = b ^ 2 - 4 * a * c

        If delta > 0 Then
            Dim x1 As Double = (-b + Math.Sqrt(delta)) / (2 * a)
            Dim x2 As Double = (-b - Math.Sqrt(delta)) / (2 * a)

            txtX1.Text = x1
            txtX2.Text = x2
            txtKQ.Text = ""

        ElseIf delta = 0 Then
            Dim x As Double = -b / (2 * a)
            txtKQ.Text = "Nghiệm kép: x = " & x
            txtX1.Text = ""
            txtX2.Text = ""

        Else
            txtKQ.Text = "Vô nghiệm"
            txtX1.Text = ""
            txtX2.Text = ""
        End If
    End Sub

    Private Sub btnXoa_Click(sender As Object, e As EventArgs) Handles btnXoa.Click
        txtA.Clear()
        txtB.Clear()
        txtC.Clear()
        txtX1.Clear()
        txtX2.Clear()
        txtKQ.Clear()
    End Sub

    Private Sub btnThoat_Click(sender As Object, e As EventArgs) Handles btnThoat.Click
        Me.Close()
    End Sub

    Private Sub Form4_Load(sender As Object, e As EventArgs) Handles MyBase.Load
        Me.BackgroundImage = My.Resources.nen5
    End Sub
End Class